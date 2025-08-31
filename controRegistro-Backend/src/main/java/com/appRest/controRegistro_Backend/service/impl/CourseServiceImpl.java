package com.appRest.controRegistro_Backend.service.impl;

import com.appRest.controRegistro_Backend.model.Course;
import com.appRest.controRegistro_Backend.repo.ICourseRepo;
import com.appRest.controRegistro_Backend.repo.IGenericRepo;
import com.appRest.controRegistro_Backend.service.ICourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl extends CrudImpl<Course, Integer> implements ICourseService {

    private final ICourseRepo repo;

    @Override
    protected IGenericRepo<Course, Integer> getRepo() {
        return repo;
    }
}
