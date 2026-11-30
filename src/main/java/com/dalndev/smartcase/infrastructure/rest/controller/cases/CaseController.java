package com.dalndev.smartcase.infrastructure.rest.controller.cases;

import com.dalndev.smartcase.domain.usecases.cases.IFindCaseUseCase;
import com.dalndev.smartcase.domain.usecases.cases.ISaveCaseUseCase;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.request.CaseRequestDto;
import com.dalndev.smartcase.infrastructure.rest.controller.cases.dto.response.CaseResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cases")
public class CaseController {

    private final IFindCaseUseCase findCaseUseCase;
    private final ISaveCaseUseCase saveCaseUseCase;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CaseResponseDto> findCaseById(@PathVariable String id) {
        return ResponseEntity.ok(findCaseUseCase.findCaseById(id));
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<CaseResponseDto> saveCase(
            @Validated @RequestBody CaseRequestDto caseDto
    ) {
        return new ResponseEntity<>(saveCaseUseCase.save(caseDto), HttpStatus.CREATED);
    }

    public ResponseEntity<CaseResponseDto> softDeleteCase() {
        return null;
    }

    public ResponseEntity<CaseResponseDto> removeCase() {
        return null;
    }
}
