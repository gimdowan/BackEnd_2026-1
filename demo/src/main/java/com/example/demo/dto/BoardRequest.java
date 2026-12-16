package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BoardRequest {

    @JsonProperty("name")
    private String name;

    public String getName() { return name; }
}
