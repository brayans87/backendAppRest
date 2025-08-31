package com.appRest.controRegistro_Backend.dto;

import com.appRest.controRegistro_Backend.model.Student;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationDTO implements Serializable {

    private Integer id;

    @NotNull
    private LocalDateTime dateRegister;

    @NotNull
    private boolean state;

    @NotNull
    private Student student;

    @NotNull
    @JsonManagedReference
    private List<DetailRegistrationDTO> detailRegistrations;

}
