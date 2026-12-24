package com.spiegel.scores352.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TeamUpdateDTO {
    @Size(min = 1, message = "'name' can't be empty")
    @JsonProperty("name")
    private String name;

    @Size(min = 1, message = "'cityTeam' can't be empty")
    @JsonProperty("cityTeam")
    private String cityTeam;

    @JsonProperty("active")
    private boolean active;
}
