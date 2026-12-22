package com.example.mtescores;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MteScoreService {
    private final MteScoreRepository repository;

    public MteScoreService(MteScoreRepository repository) {
        this.repository = repository;
    }

    public List<MteScore> listAll() {
        return repository.findAll();
    }

    public MteScore get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void save(MteScore score) {
        repository.save(score);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
