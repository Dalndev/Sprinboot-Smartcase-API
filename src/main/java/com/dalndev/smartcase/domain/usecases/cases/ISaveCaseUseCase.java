package com.dalndev.smartcase.domain.usecases.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;

public interface ISaveCaseUseCase {

    Case save(Case payload);

    Case save(String id, Case payload);

}
