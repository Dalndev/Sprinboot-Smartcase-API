package com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CaseRequestDto {
    private String id;

    @NotNull(message = "Case number is required.")
    private Integer caseNumber;

    private String alias;

    private String description;

    private String status;
}
