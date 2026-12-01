package com.dalndev.smartcase.domain.repositories.cases;

import com.dalndev.smartcase.domain.entities.cases.Case;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Dalndev
 *
 * @description
 * Definición/Contrato para implementación de metodos de interacción con
 * la información/entidades definidas en el dominio, especificamente para la entidad
 * caso (Case).
 *
 * */
public interface ICaseRepository {

    /**
     * Metodo para recuperar todos los casos registrados en el sistema.
     * */
    ArrayList<Case> findAll();

    /**
     * Metodo para recuperar un caso especificando el ID asociado al mismo.
     * */
    Optional<Case> findById(String id);

    /**
     *
     * Metodo para registrar un caso en el sistema.
     * */
    Case save(Case payload);

    /**
     * Metodo para actualizar un caso en el sistema, especificando el ID asociado
     * al mismo a modo de filtro.
     * */
    Case update(String id, Case payload);

    /**
     * Metodo para eliminar un caso del sistema, especificando el ID asociado al mismo.
     * */
    Case softDelete(String id);

    Case remove(String id);

    /**
     * Metodo para validar la existencia de un caso en el sistema.
     * */
    Boolean existsById(String id);

    Boolean existsByCaseNumber(Integer caseNumber);
}
