package com.dalndev.smartcase.application.usecases.cases;

import com.dalndev.smartcase.domain.usecases.cases.IDeleteCaseUseCase;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteCaseUseCase implements IDeleteCaseUseCase {
    @Override
    public CaseResponseDto softDeleteCase(String id) {
        return null;
    }

    @Override
    public CaseResponseDto removeCase(String id) {
        return null;
    }
}
