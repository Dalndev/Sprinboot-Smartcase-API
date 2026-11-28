package com.dalndev.smartcase.adapters.repositories.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.domain.exceptions.cases.CaseNotFoundException;
import com.dalndev.smartcase.domain.repositories.cases.ICaseRepository;
import com.dalndev.smartcase.infrastructure.persistence.jpa.entities.CaseEntity;
import com.dalndev.smartcase.infrastructure.persistence.jpa.repositories.JPACaseRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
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
    private final ModelMapper mapper;

    private final JPACaseRepository jpaCaseRepository;

    /**
     * @see <a href="https://modelmapper.org/javadoc/org/modelmapper/TypeToken.html">ModelMapper - TypeToken</>
     * */
    @Override
    public ArrayList<Case> findAll() {
        List<CaseEntity> cases = jpaCaseRepository.findAll();

        return mapper.map(cases, new TypeToken<ArrayList<Case>>() {}.getType());
    }

    @Override
    public Case findById(String id) {

        boolean existsCase = jpaCaseRepository.existsById(id);

        if (!existsCase)
            throw new CaseNotFoundException(id);

        return mapper.map(jpaCaseRepository.findById(id), Case.class);
    }

    @Override
    public Case createCase(Case payload) {
        CaseEntity caseEntity = jpaCaseRepository
                .save(mapper.map(payload, CaseEntity.class));

        return mapper.map(caseEntity, Case.class);
    }

    @Override
    public Case updateCase(String id, Case payload) {
        boolean existsCase = jpaCaseRepository.existsById(id);

        if (!existsCase)
            throw new CaseNotFoundException(id);

        CaseEntity caseEntity = jpaCaseRepository
                .save(mapper.map(payload, CaseEntity.class));

        return mapper.map(caseEntity, Case.class);
    }

    @Override
    public Case softDeleteById(String id) {
        boolean existsCase = jpaCaseRepository.existsById(id);

        if (!existsCase)
            throw new CaseNotFoundException(id);

        CaseEntity caseEntity = jpaCaseRepository.findById(id).get();

        caseEntity.setIsDeleted(true);

        jpaCaseRepository.save(caseEntity);

        return mapper.map(caseEntity, Case.class);
    }
}
