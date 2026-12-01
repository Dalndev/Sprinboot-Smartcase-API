package com.dalndev.smartcase.infrastructure.rest.controller.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.domain.usecases.cases.IDeleteCaseUseCase;
import com.dalndev.smartcase.domain.usecases.cases.IFindCaseUseCase;
import com.dalndev.smartcase.domain.usecases.cases.ISaveCaseUseCase;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.request.CaseRequestDto;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.mapper.CaseDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/cases")
public class CaseController {

    private final CaseDtoMapper mapper;

    private final IFindCaseUseCase findCaseUseCase;
    private final ISaveCaseUseCase saveCaseUseCase;
    private final IDeleteCaseUseCase deleteCaseUseCase;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CaseResponseDto> findCaseById(
            @PathVariable String id
    ) {
        return ResponseEntity.ok(
                mapper.toDto(findCaseUseCase.findById(id))
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<CaseResponseDto> saveCase(
            @Valid @RequestBody CaseRequestDto caseDto
    ) {
        Case caseDomain = mapper.toDomain(caseDto);
        Case caseSaved = saveCaseUseCase.save(caseDomain);

        return new ResponseEntity<>(mapper.toDto(caseSaved), HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CaseResponseDto> updateCase(
            @PathVariable String id,
            @Validated @RequestBody CaseRequestDto caseDto
    ) {
        Case caseDomain = mapper.toDomain(caseDto);
        Case caseSaved = saveCaseUseCase.save(id, caseDomain);

        return new ResponseEntity<>(mapper.toDto(caseSaved), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CaseResponseDto> removeCase(
            @PathVariable String id
    ) {
        Case deleted = deleteCaseUseCase.remove(id);

        return new ResponseEntity<>(mapper.toDto(deleted), HttpStatus.OK);
    }
}
