package com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CaseResponseDto {
    private String id;

    private Integer caseNumber;

    private String alias;

    private String description;

    private String caseStatus;
}
