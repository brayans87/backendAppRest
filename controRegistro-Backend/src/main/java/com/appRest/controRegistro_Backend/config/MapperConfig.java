package com.appRest.controRegistro_Backend.config;

import com.appRest.controRegistro_Backend.dto.RegistrationDTO;
import com.appRest.controRegistro_Backend.model.Registration;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean(name = "defaultMapper")
    public ModelMapper defaultMapper(){
        return new ModelMapper();
    }


}
