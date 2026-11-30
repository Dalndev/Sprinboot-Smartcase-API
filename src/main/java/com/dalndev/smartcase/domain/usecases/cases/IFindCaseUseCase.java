package com.dalndev.smartcase.domain.usecases.cases;

import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;

public interface IFindCaseUseCase {

    CaseResponseDto findCaseById(String id);

}
