package com.wikicoding.spring_students_ai_demo.service;

import com.wikicoding.spring_students_ai_demo.exceptions.InvalidQueryResponseException;
import com.wikicoding.spring_students_ai_demo.exceptions.QueryExecutionException;
import com.wikicoding.spring_students_ai_demo.persistence.repository.StudentsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class StudentsService {

    private static final String PROMPT_SUFFIX =
            " Convert this prompt into valid SQL from PostgreSQL and you are forbidden from using line breaks, " +
            "triple backticks (```) or language tags like 'sql' in your output. " +
            "Output the response as pure, unformatted text and it must end with semi-column. " +
            "Give me just the final SQL Query. The table you are querying for student(s) is named students. " +
            "The model Student has the fields int id, String name, int age, String country and Course course. " +
            "Course is an enum with Science, Literature and Sports as values.";

    private final ChatClient chatClient;
    private final StudentsRepository studentsRepository;

    public StudentsService(ChatClient.Builder chatClientBuilder, StudentsRepository studentsRepository) {
        this.chatClient = chatClientBuilder.build();
        this.studentsRepository = studentsRepository;
    }

    public List<Map<String, Object>> processPrompt(String prompt) {
        String fullPrompt = prompt + PROMPT_SUFFIX;
        log.debug("Sending prompt to OpenAI: {}", fullPrompt);

        String sqlQuery = chatClient.prompt()
                .user(fullPrompt)
                .call()
                .content();

        log.debug("Received response from OpenAI: {}", sqlQuery);

        if (sqlQuery == null || !sqlQuery.toUpperCase().contains("SELECT")) {
            throw new InvalidQueryResponseException(
                    "AI response does not contain a SELECT statement. Response was: " + sqlQuery, sqlQuery);
        }

        try {
            return studentsRepository.executeQuery(sqlQuery);
        } catch (DataAccessException e) {
            log.error("Database error executing query [{}]: {}", sqlQuery, e.getMessage());
            throw new QueryExecutionException(
                    "Database error while executing query. Query was: " + sqlQuery + ". Error: " + e.getMessage(),
                    sqlQuery, e);
        }
    }
}


