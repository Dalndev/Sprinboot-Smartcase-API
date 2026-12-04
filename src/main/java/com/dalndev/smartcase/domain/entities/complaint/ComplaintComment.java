package com.dalndev.smartcase.domain.entities.complaint;

import com.dalndev.smartcase.domain.entities.user.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ComplaintComment {

    private String id;

    private String comment;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private User author;
}
