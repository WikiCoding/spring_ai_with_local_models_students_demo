package com.wikicoding.spring_students_ai_demo.exceptions;

import lombok.Getter;

@Getter
public class InvalidQueryResponseException extends RuntimeException {

    private final String aiResponse;

    public InvalidQueryResponseException(String message, String aiResponse) {
        super(message);
        this.aiResponse = aiResponse;
    }

}

