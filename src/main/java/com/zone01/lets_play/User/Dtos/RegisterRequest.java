package com.zone01.lets_play.User.Dtos;

import com.zone01.lets_play.User.User;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "UserName is required")
        @Size(min = 6,max=22, message = "UserName must be btween 6 and 22 characters long")
        String Username,

        @NotBlank(message = "Email is required")
        @Size(min = 6,max=27, message = "Email must be btween 6 and 27 characters long")
        String Email,

        @NotBlank(message = "password is required")
        @Size(min = 6,max=27, message = "password must be at least 6 characters long")
        String password
    ) {
        public User toEntity() {
        User user = new User();
        user.setName(this.Username);
        user.setEmail(this.Email);
        user.setPassword(this.password);
        return user;
    }
    }