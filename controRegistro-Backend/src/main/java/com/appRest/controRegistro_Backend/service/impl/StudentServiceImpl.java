package com.appRest.controRegistro_Backend.service.impl;

import com.appRest.controRegistro_Backend.model.Student;
import com.appRest.controRegistro_Backend.repo.IGenericRepo;
import com.appRest.controRegistro_Backend.repo.IStudentRepo;
import com.appRest.controRegistro_Backend.service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl extends CrudImpl<Student, Integer> implements IStudentService {

    private final IStudentRepo studentRepo;

    @Override
    protected IGenericRepo<Student, Integer> getRepo() {
        return this.studentRepo;
    }

    @Override
    public List<Student> getStudentsSortedByAgeDesc() {
        return studentRepo.findAll()
                .stream()
                .sorted(Comparator.comparingInt(Student::getAge).reversed())
                .collect(Collectors.toList());
    }
}
