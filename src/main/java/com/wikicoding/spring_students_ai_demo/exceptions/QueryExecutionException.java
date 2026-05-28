package com.wikicoding.spring_students_ai_demo.exceptions;

import lombok.Getter;

@Getter
public class QueryExecutionException extends RuntimeException {

    private final String sqlQuery;

    public QueryExecutionException(String message, String sqlQuery, Throwable cause) {
        super(message, cause);
        this.sqlQuery = sqlQuery;
    }

}

