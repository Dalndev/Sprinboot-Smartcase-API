package com.dalndev.smartcase.infrastructure.rest.controller;

import com.dalndev.smartcase.domain.dto.cases.CaseResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/cases")
public class CaseController {

    @GetMapping("{id}")
    public ResponseEntity<CaseResponseDto> findCaseById(String id) {
        return ResponseEntity.ok(null);
    }

}
