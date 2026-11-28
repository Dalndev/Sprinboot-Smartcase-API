package com.dalndev.smartcase.config.beans;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Dalndev
 *
 * @description
 * Crea y configura un bean {@link ModelMapper} global para realizar mapeo entre objetos
 * mediante DTO's (Data Transformation Object).
 *
 * @see <a href="https://www.baeldung.com/java-modelmapper#bd-default-configuration">ModelMapper - Guide</>
 * */
@Configuration
public class MapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

            modelMapper
                    .getConfiguration()
                    .setMatchingStrategy(MatchingStrategies.LOOSE);

        return modelMapper;
    }
}
