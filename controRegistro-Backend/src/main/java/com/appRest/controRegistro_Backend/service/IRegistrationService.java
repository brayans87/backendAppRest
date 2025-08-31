package com.appRest.controRegistro_Backend.service;

import com.appRest.controRegistro_Backend.model.Registration;

import java.util.List;
import java.util.Map;

public interface IRegistrationService extends ICRUD<Registration, Integer> {

    Map<String, List<String>> getCourseRegistrationAndStudent();
}
