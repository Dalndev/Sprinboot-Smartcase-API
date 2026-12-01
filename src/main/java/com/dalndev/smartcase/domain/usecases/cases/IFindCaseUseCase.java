package com.dalndev.smartcase.domain.usecases.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;

public interface IFindCaseUseCase {

    Case findById(String id);

}
