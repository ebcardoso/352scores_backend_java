package com.spiegel.scores352.application.service;

import com.spiegel.scores352.application.dto.TeamCreateDTO;
import com.spiegel.scores352.application.dto.TeamDTO;
import com.spiegel.scores352.application.dto.TeamUpdateDTO;
import com.spiegel.scores352.application.mapper.TeamMapper;
import com.spiegel.scores352.domain.model.Team;
import com.spiegel.scores352.domain.repository.TeamsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TeamsServices{
    @Autowired
    private TeamsRepository repository;

    @Autowired
    private TeamMapper mapper;

    public Page<TeamDTO> listTeams(Pageable pageable) {
        return(this.repository.findAll(pageable).map(mapper::toDto));
    }

    public TeamDTO findTeamByID(Long id) {
        Team team = this.repository.getReferenceById(id);
        return(this.mapper.toDto(team));
    }

    public TeamDTO createTeam(TeamCreateDTO teamCreateDTO) {
        Team team = this.mapper.toEntity(teamCreateDTO);
        Team savedTeam = this.repository.save(team);

        return(this.mapper.toDto(savedTeam));
    }

    public TeamDTO updateTeam(Long id, TeamUpdateDTO teamUpdateDTO) {
        Team team = this.repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        this.mapper.toEntity(teamUpdateDTO, team);
        Team updatedTeam = this.repository.save(team);

        return(this.mapper.toDto(updatedTeam));
    }

    public void deleteTeam(Long id) {
        this.repository.deleteById(id);
    }
}
