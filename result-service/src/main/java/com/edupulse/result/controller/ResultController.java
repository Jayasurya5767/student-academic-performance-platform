
package com.edupulse.result.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.edupulse.result.entity.Result;
import com.edupulse.result.service.ResultService;

@RestController
@RequestMapping("/results")
public class ResultController {

    private final ResultService service;

    public ResultController(ResultService service) {
        this.service = service;
    }

    // Add result
    @PostMapping
    public Result addResult(@RequestBody Result result) {
        return service.addResult(result);
    }

    // Get all results
    @GetMapping
    public List<Result> getAllResults() {
        return service.getAllResults();
    }

    // Get result by ID
    @GetMapping("/{id}")
    public Result getResult(@PathVariable Long id) {
        return service.getResultById(id);
    }

    // Update result
    @PutMapping("/{id}")
    public Result updateResult(
            @PathVariable Long id,
            @RequestBody Result result) {
        return service.updateResult(id, result);
    }

    // Delete result
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResult(
            @PathVariable Long id) {
        service.deleteResult(id);
        return ResponseEntity.ok("Result deleted successfully");
    }
}
