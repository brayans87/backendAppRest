package com.appRest.controRegistro_Backend.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private LocalDateTime dateRegister;
    @Column(nullable = false)
    private boolean state;

    @ManyToOne
    private Student student;


    @OneToMany(cascade = CascadeType.ALL, mappedBy = "registration", orphanRemoval = true)
    private List<DetailRegistration> detailRegistrations;

}
