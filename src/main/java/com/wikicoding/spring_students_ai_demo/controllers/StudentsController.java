package com.wikicoding.spring_students_ai_demo.controllers;

import com.wikicoding.spring_students_ai_demo.exceptions.InvalidQueryResponseException;
import com.wikicoding.spring_students_ai_demo.exceptions.QueryExecutionException;
import com.wikicoding.spring_students_ai_demo.service.StudentsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentsController {

    private final StudentsService studentsService;

    public record PromptRequest(String prompt) {}

    @PostMapping
    public ResponseEntity<?> getStudents(@RequestBody PromptRequest request) {
        String prompt = request.prompt();
        try {
            List<Map<String, Object>> result = studentsService.processPrompt(prompt);
            return ResponseEntity.ok(result);
        } catch (InvalidQueryResponseException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Invalid AI response: response does not contain a SELECT statement.",
                    "aiResponse", e.getAiResponse() != null ? e.getAiResponse() : "null"
            ));
        } catch (QueryExecutionException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Database query execution failed.",
                    "query", e.getSqlQuery(),
                    "details", e.getMessage()
            ));
        }
    }
}

