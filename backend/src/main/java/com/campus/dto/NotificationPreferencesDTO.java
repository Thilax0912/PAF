package com.campus.dto;

import jakarta.validation.constraints.NotNull;

public class NotificationPreferencesDTO {
    
    @NotNull
    private Boolean bookingNotifications;
    
    @NotNull
    private Boolean ticketNotifications;
    
    @NotNull
    private Boolean commentNotifications;

    public NotificationPreferencesDTO() {}

    public NotificationPreferencesDTO(Boolean bookingNotifications, Boolean ticketNotifications, Boolean commentNotifications) {
        this.bookingNotifications = bookingNotifications;
        this.ticketNotifications = ticketNotifications;
        this.commentNotifications = commentNotifications;
    }

    public Boolean getBookingNotifications() {
        return bookingNotifications;
    }

    public void setBookingNotifications(Boolean bookingNotifications) {
        this.bookingNotifications = bookingNotifications;
    }

    public Boolean getTicketNotifications() {
        return ticketNotifications;
    }

    public void setTicketNotifications(Boolean ticketNotifications) {
        this.ticketNotifications = ticketNotifications;
    }

    public Boolean getCommentNotifications() {
        return commentNotifications;
    }

    public void setCommentNotifications(Boolean commentNotifications) {
        this.commentNotifications = commentNotifications;
    }
}
