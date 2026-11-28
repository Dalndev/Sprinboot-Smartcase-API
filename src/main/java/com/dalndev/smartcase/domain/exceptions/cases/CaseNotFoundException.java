package com.dalndev.smartcase.domain.exceptions.cases;

public class CaseNotFoundException extends RuntimeException {
    public CaseNotFoundException(String id) {
        super(String.format("Case with id [%s] not found", id));
    }
}
