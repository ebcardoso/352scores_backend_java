package com.spiegel.scores352.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TeamDTO {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("cityTeam")
    private String cityTeam;

    @JsonProperty("active")
    private boolean active;
}
