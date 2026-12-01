package com.dalndev.smartcase.application.usecases.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.domain.exceptions.cases.CaseNotFoundException;
import com.dalndev.smartcase.domain.repositories.cases.ICaseRepository;
import com.dalndev.smartcase.domain.usecases.cases.IFindCaseUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindCaseUseCase implements IFindCaseUseCase {
    private final ICaseRepository caseRepository;

    public Case findById(String id) {
        return caseRepository
                .findById(id)
                .orElseThrow(() -> new CaseNotFoundException(id));
    }

}
