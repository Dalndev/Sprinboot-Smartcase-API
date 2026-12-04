package com.dalndev.smartcase.domain.entities.complaint;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplaintDocument {

    private String id;

    private String url;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
