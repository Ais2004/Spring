package com.backnd.backnd.loader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.backnd.backnd.entity.PSX_PROFILES;
import com.backnd.backnd.repository.PSXProfilesRepository;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Component
public class DataLoader implements CommandLineRunner {

    private final PSXProfilesRepository repository;

    public DataLoader(PSXProfilesRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        var rulesResource = new ClassPathResource("rules.csv");
        var scaleResource = new ClassPathResource("scale.csv");

        try (
            BufferedReader rulesReader = new BufferedReader(new InputStreamReader(rulesResource.getInputStream(), StandardCharsets.UTF_8));
            BufferedReader scaleReader = new BufferedReader(new InputStreamReader(scaleResource.getInputStream(), StandardCharsets.UTF_8))
        ) {
            // Skip headers
            rulesReader.readLine();
            scaleReader.readLine();

            String rulesLine, scaleLine;
            while ((rulesLine = rulesReader.readLine()) != null && (scaleLine = scaleReader.readLine()) != null) {
                PSX_PROFILES profile = new PSX_PROFILES();
                profile.setMetatable_csv(rulesLine);
                profile.setScale_stringet_csv(scaleLine);
                repository.save(profile);
            }
        }
    }
}
