package com.spiegel.scores352.infrastructure.database.seeds;

import com.spiegel.scores352.domain.model.Team;
import com.spiegel.scores352.domain.repository.TeamsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.util.List;

@Order(1)
@Slf4j
@Component
@RequiredArgsConstructor
public class TeamSeeder implements CommandLineRunner {

    private final TeamsRepository teamRepository;

    @Override
    public void run(String... args) {
        if (teamRepository.count() > 0) {
            log.info("TeamSeeder ignores: table 'team' already has records.");
            return;
        }

        List<Team> teams = List.of(
            // Brazilian Serie A teams
            createTeam("Athletico/PR", "Curitiba/PR"),
            createTeam("Atlético/MG", "Belo Horizonte/MG"),
            createTeam("Bahia", "Salvador/BA"),
            createTeam("Botafogo", "Rio de Janeiro/RJ"),
            createTeam("Corinthians", "São Paulo/SP"),
            createTeam("Coritiba", "Curitiba/PR"),
            createTeam("Cruzeiro", "Belo Horizonte/MG"),
            createTeam("Fortaleza", "Fortaleza/CE"),
            createTeam("Flamengo", "Rio de Janeiro/RJ"),
            createTeam("Fluminense", "Rio de Janeiro/RJ"),
            createTeam("Grêmio", "Porto Alegre/RS"),
            createTeam("Internacional", "Porto Alegre/RS"),
            createTeam("Juventude", "Caxias do Sul/RS"),
            createTeam("Mirassol", "Mirassol/SP"),
            createTeam("Novorizontino", "Novo Horizonte/SP"),
            createTeam("Palmeiras", "São Paulo/SP"),
            createTeam("Red Bull Bragantino", "Bragança Paulista/SP"),
            createTeam("Santos", "Santos/SP"),
            createTeam("São Paulo", "São Paulo/SP"),
            createTeam("Vasco da Gama", "Rio de Janeiro/RJ"),
            createTeam("Vila Nova", "Goiânia/GO"),
            createTeam("Vitória", "Salvador/BA"),

            // Rio Grande do Norte teams
            createTeam("ABC", "Natal/RN"),
            createTeam("Alecrim", "Natal/RN"),
            createTeam("América/RN", "Natal/RN"),
            createTeam("Laguna", "Tibau do Sul/RN"),
            createTeam("Palmeira do Potengi", "Senador Elói de Souza/RN"),
            createTeam("Potiguar de Mossoró", "Mossoró/RN"),
            createTeam("QFC", "Natal/RN"),
            createTeam("Santa Cruz/RN", "Natal/RN")
        );

        teamRepository.saveAll(teams);
        log.info("{} teams inserted successfully!", teamRepository.count());
    }

    private Team createTeam(String name, String cityTeam) {
        Team team = new Team();
        team.setName(name);
        team.setCityTeam(cityTeam);
        return team;
    }
}
