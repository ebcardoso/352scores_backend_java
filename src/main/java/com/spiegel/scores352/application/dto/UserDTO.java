package com.spiegel.scores352.application.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class UserDTO {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("email")
    private String email;

    @JsonProperty("blocked")
    private boolean blocked;

    @JsonProperty("lastAccess")
    private LocalDateTime lastAccess;
}
