package com.dalndev.smartcase.infrastructure.rest.controller.cases.mapper;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.request.CaseRequestDto;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CaseDtoMapper {
    private final ModelMapper mapper;

    public Case toDomain(CaseRequestDto payload) {
        return mapper.map(payload, Case.class);
    }

    public CaseResponseDto toDto(Case entity) {
        return mapper.map(entity, CaseResponseDto.class);
    }
}
