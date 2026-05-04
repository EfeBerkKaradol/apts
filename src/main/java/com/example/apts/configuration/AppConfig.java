package com.example.apts.configuration;

import com.example.apts.entity.Rank;
import com.example.apts.entity.Soldier;
import com.example.apts.repository.SoldierRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class AppConfig {

    @Bean
    @Profile("dev")
    public CommandLineRunner loadTestData(SoldierRepository repo) {
        return args -> {
            repo.save(createSoldier("Ali Yılmaz", "TR-001", Rank.YUZBASI, "1. Tugay"));
            repo.save(createSoldier("Mehmet Demir", "TR-002", Rank.TEGMEN, "2. Tugay"));
            repo.save(createSoldier("Ayşe Kaya", "TR-003", Rank.BINBASI, "Komuta"));
            System.out.println(">>> Test verileri yüklendi");
        };
    }

    private Soldier createSoldier(String name, String sicil, Rank rank, String unit) {
        Soldier s = new Soldier();
        s.setName(name);
        s.setSicilNo(sicil);
        s.setRank(rank);
        s.setCurrentUnit(unit);
        return s;
    }
}
