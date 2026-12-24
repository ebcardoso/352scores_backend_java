package com.spiegel.scores352.application.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.spiegel.scores352.application.dto.TournamentCreateDTO;
import com.spiegel.scores352.application.dto.TournamentDTO;
import com.spiegel.scores352.application.dto.TournamentUpdateDTO;
import com.spiegel.scores352.application.mapper.TournamentMapper;
import com.spiegel.scores352.domain.model.Tournament;
import com.spiegel.scores352.domain.repository.TournamentsRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class TournamentsServices {
    @Autowired
    private TournamentsRepository tournamentsRepository;

    @Autowired
    private TournamentMapper mapper;
    
    public Page<TournamentDTO> listTournaments(Pageable pageable) {
        return(this.tournamentsRepository.findAll(pageable).map(mapper::toDto));
    }

    public TournamentDTO findTournamentById(Long id) {
        Tournament tournament = this.tournamentsRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tournament not found"));
        return(this.mapper.toDto(tournament));
    }

    public TournamentDTO createTournament(TournamentCreateDTO tournamentCreateDTO) {
        Tournament tournament = this.mapper.toEntity(tournamentCreateDTO);
        Tournament savedTournament = this.tournamentsRepository.save(tournament);

        return(this.mapper.toDto(savedTournament));
    }

    public TournamentDTO updateTournament(Long id, TournamentUpdateDTO tournamentUpdateDTO) {
        Tournament tournament = this.tournamentsRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tournament not found"));

        this.mapper.toEntity(tournamentUpdateDTO, tournament);
        Tournament updatedTournament = this.tournamentsRepository.save(tournament);

        return(this.mapper.toDto(updatedTournament));
    }
    
    public void deleteTournament(Long id) {
        Tournament tournament = this.tournamentsRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tournament not found"));
        this.tournamentsRepository.delete(tournament);
    }
}
