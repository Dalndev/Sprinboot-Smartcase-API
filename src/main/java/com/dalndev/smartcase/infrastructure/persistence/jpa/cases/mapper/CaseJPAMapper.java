package com.dalndev.smartcase.infrastructure.persistence.jpa.cases.mapper;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.infrastructure.persistence.jpa.cases.entities.CaseEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CaseJPAMapper {
    private final ModelMapper mapper;

    public Case toDomain(CaseEntity entity) {
        return mapper.map(entity, Case.class);
    }

    public CaseEntity toEntity(Case domain) {
        return mapper.map(domain, CaseEntity.class);
    }
}
