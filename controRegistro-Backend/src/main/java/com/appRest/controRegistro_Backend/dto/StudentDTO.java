package com.appRest.controRegistro_Backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {

    private Integer id;

    @NotNull
    @Size(min = 3, max = 70)
    private String name;

    @NotNull
    @Size(min = 3, max = 70)
    private String surname;

    @NotNull
    @Size(min = 3)
    private String dni;

    @NotNull
    private int age;


}
