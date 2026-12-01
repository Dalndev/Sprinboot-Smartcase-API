package com.dalndev.smartcase.application.usecases.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.domain.exceptions.cases.CaseNotFoundException;
import com.dalndev.smartcase.domain.repositories.cases.ICaseRepository;
import com.dalndev.smartcase.domain.usecases.cases.IDeleteCaseUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteCaseUseCase implements IDeleteCaseUseCase {
    private final ICaseRepository caseRepository;

    @Override
    public Case softDelete(String id) {

        Boolean exists = caseRepository.existsById(id);

        if(!exists)
            throw new CaseNotFoundException(id);

        return caseRepository.softDelete(id);
    }

    @Override
    public Case remove(String id) {

        Boolean exists = caseRepository.existsById(id);

        if(!exists)
            throw new CaseNotFoundException(id);

        return caseRepository.remove(id);
    }
}
