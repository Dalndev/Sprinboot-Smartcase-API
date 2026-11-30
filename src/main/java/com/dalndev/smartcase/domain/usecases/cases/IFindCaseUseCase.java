package com.dalndev.smartcase.domain.usecases.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;

import java.util.Optional;

public interface IFindCaseUseCase {

    Case findCaseById(String id);

}
