package com.dalndev.smartcase.application.usecases.cases;

import com.dalndev.smartcase.domain.repositories.cases.ICaseRepository;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;
import com.dalndev.smartcase.domain.usecases.cases.IFindCaseUseCase;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindCaseUseCase implements IFindCaseUseCase {
    private final ModelMapper mapper;
    private final ICaseRepository caseRepository;

    public CaseResponseDto findCaseById(String id) {
        return mapper.map(caseRepository.findById(id), CaseResponseDto.class);
    }

}
