package com.example.embedding.util;

import java.util.*;

public class TfIdfUtil {

    public static List<String> buildVocabulary(List<String> corpus) {
        Set<String> vocab = new HashSet<>();
        for (String doc : corpus) {
            vocab.addAll(Arrays.asList(doc.toLowerCase().split("\\s+")));
        }
        return new ArrayList<>(vocab);
    }

    public static double[] computeTfIdfVector(
            String document,
            List<String> corpus,
            List<String> vocabulary
    ) {
        double[] vector = new double[vocabulary.size()];

        for (int i = 0; i < vocabulary.size(); i++) {
            String term = vocabulary.get(i);
            double tf = termFrequency(term, document);
            double idf = inverseDocumentFrequency(term, corpus);
            vector[i] = tf * idf;
        }
        return vector;
    }

    private static double termFrequency(String term, String doc) {
        String[] words = doc.toLowerCase().split("\\s+");
        long count = Arrays.stream(words)
                .filter(w -> w.equals(term))
                .count();
        return (double) count / words.length;
    }

    private static double inverseDocumentFrequency(
            String term, List<String> corpus
    ) {
        long docsWithTerm = corpus.stream()
                .filter(doc -> doc.toLowerCase().contains(term))
                .count();
        return Math.log((double) corpus.size() / (1 + docsWithTerm));
    }

    public static double cosineSimilarity(double[] a, double[] b) {
        double dot = 0, magA = 0, magB = 0;
        for (int i = 0; i < a.length; i++) {
            dot += a[i] * b[i];
            magA += a[i] * a[i];
            magB += b[i] * b[i];
        }
        return dot / (Math.sqrt(magA) * Math.sqrt(magB));
    }
}
