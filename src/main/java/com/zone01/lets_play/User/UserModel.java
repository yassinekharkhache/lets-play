package com.zone01.lets_play.User;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Document("users")
public class UserModel {
    @Id
    private String id;
    private String username;
    private String password;

    private List<String> productIds = new ArrayList<>();
}
