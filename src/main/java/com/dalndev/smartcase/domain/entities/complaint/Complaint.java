package com.dalndev.smartcase.domain.entities.complaint;

import com.dalndev.smartcase.domain.entities.cases.Case;
import com.dalndev.smartcase.domain.entities.contact.Contact;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Complaint {

    private String id;

    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Contact complainant;

    private Case cases;

    private ComplainantType type;

}
