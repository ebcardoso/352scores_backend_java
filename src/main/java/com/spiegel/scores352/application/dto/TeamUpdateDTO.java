package com.spiegel.scores352.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TeamUpdateDTO {
    @JsonProperty("name")
    private String name;

    @JsonProperty("city_team")
    private String cityTeam;

    @JsonProperty("active")
    private boolean active;
}
