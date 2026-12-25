package com.spiegel.scores352.presentation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.spiegel.scores352.application.dto.TournamentCreateDTO;
import com.spiegel.scores352.application.dto.TournamentDTO;
import com.spiegel.scores352.application.dto.TournamentUpdateDTO;
import com.spiegel.scores352.application.service.TournamentsServices;
import com.spiegel.scores352.presentation.response.PaginatedResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/v1/tournaments/")
public class TournamentsController {
    @Autowired
    private TournamentsServices tournamentsServices;

    @GetMapping
    public ResponseEntity<PaginatedResponse<TournamentDTO>> listTournaments(Pageable pageable) {
        Page<TournamentDTO> page = this.tournamentsServices.listTournaments(pageable);
        PaginatedResponse<TournamentDTO> response = new PaginatedResponse<TournamentDTO>(page);
        return(ResponseEntity.ok(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TournamentDTO> findTournamentById(@PathVariable Long id) {
        TournamentDTO response = this.tournamentsServices.findTournamentById(id);
        return(ResponseEntity.ok(response));
    }

    @PostMapping
    public ResponseEntity<TournamentDTO> createTournament(@RequestBody @Valid TournamentCreateDTO tournamentDTO) {
        TournamentDTO response = this.tournamentsServices.createTournament(tournamentDTO);
        return(ResponseEntity.ok(response));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TournamentDTO> updateTournament(@PathVariable Long id, @RequestBody @Valid TournamentUpdateDTO tournamentDTO) {
        TournamentDTO response = this.tournamentsServices.updateTournament(id, tournamentDTO);
        return(ResponseEntity.ok(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTournament(@PathVariable Long id) {
        this.tournamentsServices.deleteTournament(id);
        return(ResponseEntity.noContent().build());
    }
}
