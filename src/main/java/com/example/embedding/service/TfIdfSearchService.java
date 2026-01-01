package com.example.embedding.service;

import com.example.embedding.model.TextEntity;
import com.example.embedding.repository.TextRepository;
import com.example.embedding.util.TfIdfUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TfIdfSearchService {

    private final TextRepository repo;

    public TfIdfSearchService(TextRepository repo) {
        this.repo = repo;
    }

    public List<Result> search(String query) {

        List<TextEntity> documents = repo.findAll();

        if (documents.isEmpty()) {
            return new ArrayList<>(); // Java 8 fix
        }

        List<String> corpus = documents.stream()
                .map(TextEntity::getText)
                .collect(Collectors.toList());

        List<String> vocabulary =
                TfIdfUtil.buildVocabulary(corpus);

        double[] queryVector =
                TfIdfUtil.computeTfIdfVector(
                        query,
                        corpus,
                        vocabulary
                );

        return documents.stream()
                .map(doc -> {
                    double[] docVector =
                            TfIdfUtil.computeTfIdfVector(
                                    doc.getText(),
                                    corpus,
                                    vocabulary
                            );

                    double score =
                            TfIdfUtil.cosineSimilarity(
                                    queryVector,
                                    docVector
                            );

                    return new Result(doc.getText(), score);
                })
                .sorted(Comparator.comparingDouble(
                        (Result r) -> r.score
                ).reversed())
                .collect(Collectors.toList());
    }

    public static class Result {
        public String text;
        public double score;

        public Result(String text, double score) {
            this.text = text;
            this.score = score;
        }
    }
}
