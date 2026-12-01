package com.dalndev.smartcase.adapters.repositories.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.domain.exceptions.cases.CaseNotFoundException;
import com.dalndev.smartcase.domain.repositories.cases.ICaseRepository;
import com.dalndev.smartcase.infrastructure.persistence.jpa.cases.entities.CaseEntity;
import com.dalndev.smartcase.infrastructure.persistence.jpa.cases.mapper.CaseJPAMapper;
import com.dalndev.smartcase.infrastructure.persistence.jpa.cases.repositories.JPACaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author Dalndev
 *
 * @description
 * Implementación de metodos de transformación/interacción de la entidad caso (Case)
 * entre las capas de Dominio e Infraestructura.
 * */
@Component
@RequiredArgsConstructor
public class JPACaseRepositoryAdapter implements ICaseRepository {
    private final CaseJPAMapper caseMapper;
    private final JPACaseRepository jpaCaseRepository;

    /**
     * @see <a href="https://modelmapper.org/javadoc/org/modelmapper/TypeToken.html">ModelMapper - TypeToken</>
     * */
    @Override
    public ArrayList<Case> findAll() {
        return jpaCaseRepository
                .findAll()
                .stream()
                .map(caseMapper::toDomain)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public Optional<Case> findById(String id) {
        return jpaCaseRepository
                .findById(id)
                .map(caseMapper::toDomain);
    }

    @Override
    public Case save(Case payload) {
        CaseEntity caseEntity = caseMapper.toEntity(payload);
        CaseEntity caseSaved = jpaCaseRepository.save(caseEntity);

        return caseMapper.toDomain(caseSaved);
    }

    @Override
    public Case update(String id, Case payload) {
        CaseEntity caseEntity = caseMapper.toEntity(payload);
        CaseEntity caseUpdated = jpaCaseRepository.save(caseEntity);

        return caseMapper.toDomain(caseUpdated);
    }

    @Override
    public Case softDelete(String id) {
        CaseEntity caseEntity = jpaCaseRepository
                .findById(id)
                .orElseThrow(() -> new CaseNotFoundException(id));

        caseEntity.setIsDeleted(true);

        CaseEntity caseUpdated = jpaCaseRepository
                .save(caseEntity);

        return caseMapper.toDomain(caseUpdated);
    }

    public Case remove(String id) {
        CaseEntity cachedEntity = jpaCaseRepository
                .findById(id)
                .orElseThrow(() -> new CaseNotFoundException(id));

        jpaCaseRepository.deleteById(id);

        return caseMapper.toDomain(cachedEntity);
    }

    @Override
    public Boolean existsById(String id) {
        return jpaCaseRepository.existsById(id);
    }

    public Boolean existsByCaseNumber(Integer caseNumber) {
        return jpaCaseRepository.existsByCaseNumber(caseNumber);
    }
}
