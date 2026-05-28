package com.wikicoding.spring_students_ai_demo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) {
        log.info("Inserting initial student data...");

        jdbcTemplate.update(
                "INSERT INTO students (name, age, country, course) VALUES (?, ?, ?, ?)",
                "Alice Smith", 20, "USA", "Science");

        jdbcTemplate.update(
                "INSERT INTO students (name, age, country, course) VALUES (?, ?, ?, ?)",
                "Bob Johnson", 22, "UK", "Literature");

        jdbcTemplate.update(
                "INSERT INTO students (name, age, country, course) VALUES (?, ?, ?, ?)",
                "Carlos Mendez", 19, "Spain", "Sports");

        jdbcTemplate.update(
                "INSERT INTO students (name, age, country, course) VALUES (?, ?, ?, ?)",
                "Diana Chen", 21, "China", "Science");

        jdbcTemplate.update(
                "INSERT INTO students (name, age, country, course) VALUES (?, ?, ?, ?)",
                "Emma Wilson", 23, "Australia", "Literature");

        log.info("Initial student data inserted successfully.");
    }
}

