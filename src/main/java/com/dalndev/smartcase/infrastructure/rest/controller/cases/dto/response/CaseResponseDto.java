package com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CaseResponseDto {
    private String id;

    private Integer caseNumber;

    private String alias;

    private String description;

    private String caseStatus;
}
