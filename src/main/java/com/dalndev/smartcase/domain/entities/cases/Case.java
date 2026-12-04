package com.dalndev.smartcase.domain.entities.cases;

import com.dalndev.smartcase.domain.entities.complaint.ComplaintComment;
import com.dalndev.smartcase.domain.entities.complaint.ComplaintDocument;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * @author Dalndev
 *
 * @description
 * Representa la abstracción de la logica de negocio para la entidad caso (Case) en la
 * capa del dominio, donde se puede mapear la información basica asociada a un caso (negocio) a
 * una entidad del sistema.
 *
 * @see <a href="https://projectlombok.org/features/constructor">Lombok - @ArgsConstructor</a>
 * @see <a href="https://projectlombok.org/features/Data">Lombok - @Data</a>
 * @see <a href="https://projectlombok.org/features/Builder">Lombok - @Builder</a>
 * */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Case {

    private String id;

    private Integer caseNumber;

    private String title;

    private String description;

    private CaseStatus caseStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Set<ComplaintComment> comments;

    private Set<ComplaintDocument> documents;
}
