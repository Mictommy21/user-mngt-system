package com.dailycodebuffer.user_mngt_system.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class User {

    private Long id;
    private String firstName;
    private String lastName;
    private String emailId;

    public User(Long id, String firstName, String lastName, String emailId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.emailId = emailId;
    }

    public User() {
    }
}