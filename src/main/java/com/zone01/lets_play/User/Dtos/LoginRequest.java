package com.zone01.lets_play.User.Dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "Email is required")
        @Size(min = 6,max=27, message = "Email must be btween 6 and 27 characters long")
        String Email,

        @NotBlank(message = "password is required")
        @Size(min = 6,max=27, message = "password must be at least 6 characters long")
        String password
    ){
    }