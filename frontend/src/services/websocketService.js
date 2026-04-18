import SockJS from 'sockjs-client';
import { Client } from '@stomp/stompjs';

class WebSocketService {
  constructor() {
    this.client = null;
    this.connected = false;
    this.subscriptions = new Map();
  }

  connect(token, userId) {
    return new Promise((resolve, reject) => {
      this.client = new Client({
        webSocketFactory: () => new SockJS('http://localhost:8080/api/ws'),
        connectHeaders: {
          Authorization: `Bearer ${token}`
        },
        debug: (str) => {
          console.log('STOMP Debug:', str);
        },
        reconnectDelay: 5000,
        heartbeatIncoming: 4000,
        heartbeatOutgoing: 4000,
      });

      this.client.onConnect = (frame) => {
        console.log('Connected to WebSocket:', frame);
        this.connected = true;
        this.setupSubscriptions(userId);
        resolve();
      };

      this.client.onStompError = (frame) => {
        console.error('WebSocket connection error:', frame);
        this.connected = false;
        reject(frame);
      };

      this.client.activate();
    });
  }

  setupSubscriptions(userId) {
    if (!this.connected || !this.client) return;

    const notificationSubscription = this.client.subscribe(
      `/user/${userId}/queue/notifications`,
      (message) => {
        const notification = JSON.parse(message.body);
        this.handleNotification(notification);
      }
    );

    const unreadCountSubscription = this.client.subscribe(
      `/user/${userId}/queue/unread-count`,
      (message) => {
        const count = JSON.parse(message.body);
        this.handleUnreadCountUpdate(count);
      }
    );

    this.subscriptions.set('notifications', notificationSubscription);
    this.subscriptions.set('unreadCount', unreadCountSubscription);
  }

  handleNotification(notification) {
    this.emit('notification', notification);
  }

  handleUnreadCountUpdate(count) {
    this.emit('unreadCount', count);
  }

  disconnect() {
    if (this.client && this.connected) {
      this.client.deactivate();
      this.connected = false;
      this.subscriptions.clear();
    }
  }

  on(event, callback) {
    if (!this.eventListeners) {
      this.eventListeners = new Map();
    }
    
    if (!this.eventListeners.has(event)) {
      this.eventListeners.set(event, []);
    }
    
    this.eventListeners.get(event).push(callback);
  }

  off(event, callback) {
    if (this.eventListeners && this.eventListeners.has(event)) {
      const listeners = this.eventListeners.get(event);
      const index = listeners.indexOf(callback);
      if (index > -1) {
        listeners.splice(index, 1);
      }
    }
  }

  emit(event, data) {
    if (this.eventListeners && this.eventListeners.has(event)) {
      this.eventListeners.get(event).forEach(callback => callback(data));
    }
  }

  isConnected() {
    return this.connected;
  }
}

export default new WebSocketService();
