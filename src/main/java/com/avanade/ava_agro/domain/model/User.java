package com.avanade.ava_agro.domain.model;

import com.avanade.ava_agro.domain.enums.UserRole;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString(exclude = "password")
public class User {

    private String id;
    private String login;
    private String name;
    private String password;
    private UserRole role;
}
