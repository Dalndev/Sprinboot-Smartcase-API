package com.dalndev.smartcase.adapters.repositories.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.domain.repositories.cases.ICaseRepository;
import com.dalndev.smartcase.infrastructure.persistence.jpa.cases.entities.CaseEntity;
import com.dalndev.smartcase.infrastructure.persistence.jpa.cases.mapper.CaseJPAMapper;
import com.dalndev.smartcase.infrastructure.persistence.jpa.cases.repositories.JPACaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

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
    public List<Case> findAll() {
        return jpaCaseRepository
                .findAll()
                .stream()
                .map(caseMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Case> findById(String id) {
        return jpaCaseRepository
                .findById(id)
                .map(caseMapper::toDomain);
    }

    @Override
    public Case createCase(Case payload) {
        CaseEntity entity = caseMapper.toEntity(payload);
        CaseEntity saved = jpaCaseRepository.save(entity);

        return caseMapper.toDomain(saved);
    }

    @Override
    public Case updateCase(String id, Case payload) {
        return null;
    }

    @Override
    public Case softDeleteById(String id) {
        return null;
    }

    @Override
    public Boolean existsCaseById(String id) {
        return null;
    }
}
