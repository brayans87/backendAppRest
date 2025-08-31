package com.appRest.controRegistro_Backend.service.impl;

import com.appRest.controRegistro_Backend.model.Registration;
import com.appRest.controRegistro_Backend.model.Student;
import com.appRest.controRegistro_Backend.repo.IGenericRepo;
import com.appRest.controRegistro_Backend.repo.IRegistrationRepo;
import com.appRest.controRegistro_Backend.service.IRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl extends CrudImpl<Registration, Integer> implements IRegistrationService {

   private final IRegistrationRepo repo;

    @Override
    protected IGenericRepo<Registration, Integer> getRepo() {
        return repo;
    }

    @Override
    public Map<String,List<String>> getCourseRegistrationAndStudent() {

        return this.repo.findAll().stream()
                .flatMap(r -> r.getDetailRegistrations().stream())
                .collect(Collectors.groupingBy(
                        registration -> registration.getCourse().getName(),
                        Collectors.mapping(
                                registration -> registration.getRegistration().getStudent().getName(),
                                Collectors.toList()
                        )
                ));


    }
}
