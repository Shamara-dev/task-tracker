package com.github.shamaradev.tasktracker.model.dto;

public record ErrorResponse(
        int status,
        String message,
        String details
) {
}
