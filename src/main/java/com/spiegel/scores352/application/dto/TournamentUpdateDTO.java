package com.spiegel.scores352.application.dto;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TournamentUpdateDTO {
    @JsonProperty("name")
    @Size(min = 1, message = "'name' can't be empty")
    private String name;

    @JsonProperty("startDate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("endDate")
    private LocalDate endDate;

    @Min(value = 1, message = "Tournament type must be greater than or equal to 1")
    @Max(value = 3, message = "Tournament type must be less than or equal to 3")
    @JsonProperty("tournamentType")
    private Integer tournamentType;

    @JsonProperty("active")
    private boolean active;
}
