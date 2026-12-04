package com.dalndev.smartcase.domain.entities.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Profile {

    private Integer id;

    private String avatarUrl;

    private String firstname;

    private String lastname;
}
