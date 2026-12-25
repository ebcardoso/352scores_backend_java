package com.spiegel.scores352.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreateDTO {
    @JsonProperty("name")
    @NotBlank(message = "'name' is required")
    @Size(max = 100, message = "'name' must be at most 100 characters")
    private String name;

    @JsonProperty("email")
    @NotBlank(message = "'email' is required")
    @Email(message = "'email' must be valid")
    @Size(max = 254, message = "'email' must be at most 254 characters")
    private String email;

    @JsonProperty("password")
    @Size(min = 8, message = "'password' must be at least 8 characters")
    private String password;

    @JsonProperty("blocked")
    private boolean blocked;
}
