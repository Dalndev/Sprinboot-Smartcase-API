package com.dalndev.smartcase.application.usecases.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.domain.exceptions.cases.CaseAlreadyExistsException;
import com.dalndev.smartcase.domain.exceptions.cases.CaseNotFoundException;
import com.dalndev.smartcase.domain.repositories.cases.ICaseRepository;
import com.dalndev.smartcase.domain.usecases.cases.ISaveCaseUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SaveCaseUseCase implements ISaveCaseUseCase {
    private final ICaseRepository caseRepository;

    @Override
    public Case save(Case payload) {
        return caseRepository.save(payload);
    }

    @Override
    public Case save(String id, Case payload) {
        Boolean exists = caseRepository.existsById(id);

        if (!exists)
            throw new CaseNotFoundException(id);

        Integer caseNumber = payload.getCaseNumber();
        Boolean existsByCaseNumber = caseRepository.existsByCaseNumber(caseNumber);

        if (existsByCaseNumber)
            throw new CaseAlreadyExistsException(caseNumber);


        return  caseRepository.update(id, payload);
    }
}
