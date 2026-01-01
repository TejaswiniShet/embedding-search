package com.example.embedding.repository;

import com.example.embedding.model.TextEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TextRepository
        extends MongoRepository<TextEntity, String> {
}
