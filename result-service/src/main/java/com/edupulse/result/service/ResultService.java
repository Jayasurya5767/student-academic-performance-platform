
package com.edupulse.result.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.edupulse.result.entity.Result;
import com.edupulse.result.repository.ResultRepository;

@Service
public class ResultService {

    private final ResultRepository repository;

    public ResultService(ResultRepository repository) {
        this.repository = repository;
    }

    // Add result
    public Result addResult(Result result) {
        return repository.save(result);
    }

    // Get all results
    public List<Result> getAllResults() {
        return repository.findAll();
    }

    // Get result by ID
    public Result getResultById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Result not found"));
    }

    // Update result
    public Result updateResult(Long id, Result result) {

        Result old = getResultById(id);

        old.setStudentId(result.getStudentId());
        old.setSubject(result.getSubject());
        old.setMarks(result.getMarks());

        return repository.save(old);
    }

    // Delete result
    public void deleteResult(Long id) {
        repository.deleteById(id);
    }
}
