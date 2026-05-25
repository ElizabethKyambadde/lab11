package com.example.lab11;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScoreRepository extends MongoRepository<Score, String> {

    List<Score> findTop10ByOrderByTriesAsc();
}