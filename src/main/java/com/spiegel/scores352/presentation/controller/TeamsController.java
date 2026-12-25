package com.spiegel.scores352.presentation.controller;

import com.spiegel.scores352.application.dto.TeamCreateDTO;
import com.spiegel.scores352.application.dto.TeamDTO;
import com.spiegel.scores352.application.dto.TeamUpdateDTO;
import com.spiegel.scores352.application.service.TeamsServices;
import com.spiegel.scores352.presentation.response.PaginatedResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/teams/")
public class TeamsController {
    @Autowired
    private TeamsServices teamsServices;

    @GetMapping
    public ResponseEntity<PaginatedResponse<TeamDTO>> listTeams(Pageable pageable) {
        Page<TeamDTO> page = this.teamsServices.listTeams(pageable);
        PaginatedResponse<TeamDTO> response = new PaginatedResponse<TeamDTO>(page);
        return(ResponseEntity.ok(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeamDTO> findTeamById(@PathVariable Long id) {
        TeamDTO response = this.teamsServices.findTeamByID(id);
        return(ResponseEntity.ok(response));
    }

    @PostMapping
    public ResponseEntity<TeamDTO> createTeam(@RequestBody @Valid TeamCreateDTO teamDTO) {
        TeamDTO response = this.teamsServices.createTeam(teamDTO);
        return(ResponseEntity.ok(response));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TeamDTO> updateTeam(@PathVariable Long id, @RequestBody @Valid TeamUpdateDTO teamDTO) {
        TeamDTO response = this.teamsServices.updateTeam(id, teamDTO);
        return(ResponseEntity.ok(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long id) {
        this.teamsServices.deleteTeam(id);
        return(ResponseEntity.noContent().build());
    }
}
