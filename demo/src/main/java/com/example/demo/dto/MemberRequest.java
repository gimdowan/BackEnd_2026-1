package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MemberRequest {

    @JsonProperty("name")
    private String name;

    @JsonProperty("email")
    private String email;

    @JsonProperty("password")
    private String password;

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
}