package com.appRest.controRegistro_Backend.controller;

import com.appRest.controRegistro_Backend.dto.CourseDTO;
import com.appRest.controRegistro_Backend.model.Course;
import com.appRest.controRegistro_Backend.service.ICourseService;
import com.appRest.controRegistro_Backend.util.MapperUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/courses")
@RequiredArgsConstructor
public class CourseController {

    private final ICourseService courseService;
    private final MapperUtil mapperUtil;

    @GetMapping
    public ResponseEntity<List<CourseDTO>> findAll() throws Exception{
        List<CourseDTO> list = mapperUtil.mapList(courseService.findAll(), CourseDTO.class, "defaultMapper");
        return ResponseEntity.ok(list);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<CourseDTO> findById(@PathVariable("id") Integer id) throws Exception{
        CourseDTO courseDTO = mapperUtil.map(courseService.findById(id), CourseDTO.class, "defaultMapper");
        return ResponseEntity.ok(courseDTO);
    }

    @GetMapping(path = "/pageable")
    public ResponseEntity<Page<Course>> listPage(Pageable pageable) throws Exception{
        Page<Course> courses = this.courseService.listPage(pageable);
        return ResponseEntity.ok(courses);

    }

    @PostMapping
    public ResponseEntity<Course> create (@Valid @RequestBody CourseDTO courseDTO) throws Exception{

        Course course = this.courseService.save(mapperUtil.map(courseDTO, Course.class, "defaultMapper"));
        return ResponseEntity.ok(course);

    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Course> update (@Valid @PathVariable("id") Integer id, @RequestBody CourseDTO courseDTO) throws Exception{

        courseDTO.setId(id);
        Course course = this.courseService.update(mapperUtil.map(courseDTO, Course.class, "defaultMapper"), id);
        return ResponseEntity.ok(course);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete (@PathVariable("id") Integer id) throws Exception{
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
