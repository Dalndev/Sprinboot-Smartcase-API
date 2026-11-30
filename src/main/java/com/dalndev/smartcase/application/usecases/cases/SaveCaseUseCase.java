package com.dalndev.smartcase.application.usecases.cases;

import com.dalndev.smartcase.domain.repositories.cases.ICaseRepository;
import com.dalndev.smartcase.domain.usecases.cases.ISaveCaseUseCase;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.request.CaseRequestDto;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SaveCaseUseCase implements ISaveCaseUseCase {
    private final ICaseRepository caseRepository;

    @Override
    public CaseResponseDto save(CaseRequestDto payload) {
        return null;
    }

    @Override
    public CaseResponseDto save(String id, CaseRequestDto payload) {
        return null;
    }
}
