package com.spiegel.scores352.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateDTO {
    @JsonProperty("name")
    @Size(min = 1, max = 100, message = "'name' must be between 1 and 100 characters")
    private String name;

    @JsonProperty("email")
    @Email(message = "'email' must be valid")
    @Size(max = 254, message = "'email' must be at most 254 characters")
    private String email;

    @JsonProperty("blocked")
    private Boolean blocked;
}
