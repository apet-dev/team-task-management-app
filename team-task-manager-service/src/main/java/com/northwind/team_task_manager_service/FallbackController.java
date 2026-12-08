package com.northwind.team_task_manager_service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
public class FallbackController {
    @RequestMapping("/fallback/tasks")
    public ProblemDetail productServiceFallback() {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.SERVICE_UNAVAILABLE,
                "The product catalog is temporarily unavailable. Please try again shortly.");
        problem.setType(URI.create("https://lovalhost/problems/service-unavailable"));
        return problem;
    }
}
