package com.ctos.dummy.library.exception.dto;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : ErrorResponseDto
 */

@Data
@Builder
public class ErrorResponseDto {

    private LocalDateTime timestamp;
    private String message;
    private String errorCode;

    private HttpStatus status;
    private int statusCode;

    private String details;
}
