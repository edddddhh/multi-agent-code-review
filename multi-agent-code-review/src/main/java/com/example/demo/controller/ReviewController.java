package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.service.ReviewOrchestrator;
import com.example.demo.model.CodeReviewRequest;

@RestController
@RequestMapping("/review")
public class ReviewController {

    private final ReviewOrchestrator orchestrator;

    public ReviewController(ReviewOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @PostMapping
    public String review(@RequestBody CodeReviewRequest request) throws Exception {
        return orchestrator.reviewAll(request.getCode());
    }
}