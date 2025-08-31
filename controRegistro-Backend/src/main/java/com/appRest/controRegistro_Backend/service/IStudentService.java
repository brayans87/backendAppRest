package com.appRest.controRegistro_Backend.service;

import com.appRest.controRegistro_Backend.model.Student;

import java.util.List;

public interface IStudentService extends ICRUD<Student, Integer>{

    List<Student> getStudentsSortedByAgeDesc();


}
