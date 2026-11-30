package com.dalndev.smartcase.domain.usecases.cases;

import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;

public interface IDeleteCaseUseCase {

    CaseResponseDto softDeleteCase(String id);

    CaseResponseDto removeCase(String id);
}
