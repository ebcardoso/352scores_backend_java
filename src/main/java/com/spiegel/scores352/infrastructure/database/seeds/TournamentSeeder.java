package com.spiegel.scores352.infrastructure.database.seeds;

import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import com.spiegel.scores352.domain.model.Tournament;
import com.spiegel.scores352.domain.repository.TournamentsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Order(2)
@Slf4j
@Component
@RequiredArgsConstructor
public class TournamentSeeder implements CommandLineRunner {

    private final TournamentsRepository tournamentRepository;

    @Override
    public void run(String... args) {
        if (tournamentRepository.count() > 0) {
            log.info("TournamentSeeder ignores: table 'tournament' already has records.");
            return;
        }

        int currentYear = Year.now().getValue();

        Tournament copaDoBrasil = createTournament(
                "Copa do Brasil " + currentYear,
                LocalDate.of(currentYear, Month.JANUARY, 20),
                LocalDate.of(currentYear, Month.DECEMBER, 10),
                1,
                false
        );

        Tournament campeonatoBrasileiro = createTournament(
                "Campeonato Brasileiro " + currentYear,
                LocalDate.of(currentYear, Month.JANUARY, 20),
                LocalDate.of(currentYear, Month.DECEMBER, 10),
                1,
                true
        );

        Tournament campeonatoPotiguar = createTournament(
                "Campeonato Potiguar " + currentYear,
                LocalDate.of(currentYear, Month.JANUARY, 10),
                LocalDate.of(currentYear, Month.APRIL, 30),
                1,
                true
        );

        tournamentRepository.saveAll(List.of(copaDoBrasil, campeonatoBrasileiro, campeonatoPotiguar));
        log.info("{} tournaments inserted successfully!", tournamentRepository.count());
    }

    private Tournament createTournament(String name, LocalDate startDate, LocalDate endDate, int type, boolean active) {
        Tournament tournament = new Tournament();
        tournament.setName(name);
        tournament.setStartDate(startDate);
        tournament.setEndDate(endDate);
        tournament.setTournamentType(type);
        tournament.setActive(active);
        return tournament;
    }
}
