package com.dalndev.smartcase.domain.usecases.cases;

import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.request.CaseRequestDto;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;

import java.util.Optional;

public interface ISaveCaseUseCase {

    CaseResponseDto save(CaseRequestDto payload);

    CaseResponseDto save(String id, CaseRequestDto payload);

}
