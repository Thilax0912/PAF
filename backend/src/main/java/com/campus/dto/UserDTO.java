package com.campus.dto;

import com.campus.model.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserDTO {
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String fullName;

    @NotBlank
    @Size(max = 100)
    @Email
    private String email;

    private Role role;
    private String avatarUrl;
    private Boolean bookingNotifications;
    private Boolean ticketNotifications;
    private Boolean commentNotifications;

    public UserDTO() {}

    public UserDTO(Long id, String fullName, String email, Role role, String avatarUrl,
                   Boolean bookingNotifications, Boolean ticketNotifications, Boolean commentNotifications) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.avatarUrl = avatarUrl;
        this.bookingNotifications = bookingNotifications;
        this.ticketNotifications = ticketNotifications;
        this.commentNotifications = commentNotifications;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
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
