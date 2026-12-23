package com.spiegel.scores352.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "team")
public class Team extends BaseModel {    
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "city_team", nullable = false)
    private String cityTeam;

    @Column(name = "is_active", nullable = false)
    private boolean active;
}
