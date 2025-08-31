package com.appRest.controRegistro_Backend.dto;

import com.appRest.controRegistro_Backend.model.Course;
import com.appRest.controRegistro_Backend.model.Registration;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetailRegistrationDTO implements Serializable {

    private Integer id;

    @NotNull
    @Size(min = 3, max = 50)
    private String classRoom;

    @NotNull
    private Course course;

    @JsonBackReference
    private RegistrationDTO registration;

}
