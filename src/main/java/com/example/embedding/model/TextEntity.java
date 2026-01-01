package com.example.embedding.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "documents")
public class TextEntity {

    @Id
    private String id;

    private String text;
    private double[] embedding;

    public TextEntity() {}

    public TextEntity(String text, double[] embedding) {
        this.text = text;
        this.embedding = embedding;
    }

    public String getText() {
        return text;
    }

    public double[] getEmbedding() {
        return embedding;
    }
}
