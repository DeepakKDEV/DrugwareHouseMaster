package com.example.wereHouseMaster.exceptionGlobal;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
