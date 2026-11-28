package com.dalndev.smartcase.domain.exceptions.cases;

public class CaseAlreadyExistsException extends RuntimeException {
    public CaseAlreadyExistsException(String id) {
        super(String.format("Case with id [%s] already exists.", id));
    }
}
