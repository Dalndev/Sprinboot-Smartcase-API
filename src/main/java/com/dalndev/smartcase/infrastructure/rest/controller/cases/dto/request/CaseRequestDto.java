package com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.Optional;

@Data
@Builder
public class CaseRequestDto {
    private Optional<String> id;

    @NotBlank(message = "Case number is required.")
    private Integer caseNumber;

    private Optional<String> alias;

    private Optional<String> description;

    private Optional<String> status;
}
