package com.dalndev.smartcase.infrastructure.rest.controller.cases;

import com.dalndev.smartcase.domain.usecases.cases.IDeleteCaseUseCase;
import com.dalndev.smartcase.domain.usecases.cases.IFindCaseUseCase;
import com.dalndev.smartcase.domain.usecases.cases.ISaveCaseUseCase;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.request.CaseRequestDto;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.mapper.CaseDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/cases", consumes = MediaType.APPLICATION_JSON_VALUE)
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
                mapper.toDto(findCaseUseCase.findCaseById(id))
        );
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CaseResponseDto> saveCase(
            @Validated @RequestBody CaseRequestDto caseDto
    ) {
        return new ResponseEntity<>(saveCaseUseCase.save(caseDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CaseResponseDto> updateCase(
            @PathVariable String id,
            @Validated @RequestBody CaseRequestDto caseDto
    ) {
        return new ResponseEntity<>(saveCaseUseCase.save(id, caseDto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CaseResponseDto> removeCase(
            @PathVariable String id
    ) {
        return new ResponseEntity<>(deleteCaseUseCase.removeCase(id), HttpStatus.OK);
    }
}
