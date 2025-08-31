package com.appRest.controRegistro_Backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetailRegistration {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(nullable = false)
        private String classRoom;

        @ManyToOne
        private Course course;

        @ManyToOne
        @JoinColumn(name = "registration_id", nullable = false, foreignKey = @ForeignKey(name = "FK_REGIS_DETAIL"))
        private Registration registration;

}
