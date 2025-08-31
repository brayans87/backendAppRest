package com.appRest.controRegistro_Backend.util;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class MapperUtil {

    private final ApplicationContext applicationContext;

    public <S, T> T map(S source, Class<T> targetClass, String mapperQualifier) {
        ModelMapper modelMapper = getModelMapper(mapperQualifier);
        return modelMapper.map(source, targetClass);
    }

    public<S, T> List<T> mapList(List<S> source, Class<T> targetClass, String mapperQualifier) {
        ModelMapper modelMapper = getModelMapper(mapperQualifier);
        return source
                .stream()
                .map(e -> modelMapper.map(e, targetClass ))
                .collect(Collectors.toList());
    }

    private ModelMapper getModelMapper(String mapperQualifier) {

        return applicationContext.getBean(mapperQualifier,  ModelMapper.class);
    }


}
