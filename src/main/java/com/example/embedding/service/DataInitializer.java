package com.example.embedding.service;

import com.example.embedding.model.TextEntity;
import com.example.embedding.repository.TextRepository;
import com.example.embedding.util.TfIdfUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TextRepository repo;

    public DataInitializer(TextRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {

        if (repo.count() > 0) return;

        List<String> documents = Arrays.asList(
                "India is a country",
                "United States of America",
                "Canada is in North America",
                "Germany is in Europe",
                "United Kingdom has London"
        );

        // 🔹 Build shared vocabulary
        List<String> vocabulary =
                TfIdfUtil.buildVocabulary(documents);

        for (String text : documents) {
            double[] embedding =
                    TfIdfUtil.computeTfIdfVector(
                            text,
                            documents,
                            vocabulary
                    );

            repo.save(new TextEntity(text, embedding));
        }
    }
}
