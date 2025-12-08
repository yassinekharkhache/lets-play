package com.zone01.lets_play.User;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document("users")
@Data
public class User {
    @Id
    private String id;
    private String name;
    @Indexed(unique = true)
    private String email;
    private String password;
    private String role;
    User(  String name,String email,String password,String role){
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }
}