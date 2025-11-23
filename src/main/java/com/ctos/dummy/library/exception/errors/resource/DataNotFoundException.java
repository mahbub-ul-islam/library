package com.ctos.dummy.library.exception.errors.resource;

import com.ctos.dummy.library.exception.errors.application.ApplicationException;
import org.springframework.http.HttpStatus;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : DataNotFoundException
 */

public class DataNotFoundException extends ApplicationException {
    public DataNotFoundException(String message) {
        super(message, "DATA_NOT_FOUND", HttpStatus.NOT_FOUND);
    }
}
