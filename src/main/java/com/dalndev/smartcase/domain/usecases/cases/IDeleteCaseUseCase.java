package com.dalndev.smartcase.domain.usecases.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;

public interface IDeleteCaseUseCase {

    Case softDelete(String id);

    Case remove(String id);
}
