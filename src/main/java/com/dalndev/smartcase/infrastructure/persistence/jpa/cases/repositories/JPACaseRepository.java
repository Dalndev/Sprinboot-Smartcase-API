package com.dalndev.smartcase.infrastructure.persistence.jpa.cases.repositories;

import com.dalndev.smartcase.infrastructure.persistence.jpa.cases.entities.CaseEntity;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Dalndev
 *
 * @description
 * Representa la implementación ...
 * */
public interface JPACaseRepository extends JpaRepository<CaseEntity, String> {

    /**
     * @param id Identificador del caso.
     *
     * @description
     *  JPA Query Methods (Derived Query). Permite comprobar la condición "¿Existe un caso registrado con el siguiente Id?".
     *
     * @see <a href="https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html#jpa.query-methods.named-queries"></a>
     * @return boolean
     * */
    boolean existsById(@NonNull String id);

    boolean existsByCaseNumber(Integer caseNumber);
}
