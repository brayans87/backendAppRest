package com.appRest.controRegistro_Backend.controller;

import com.appRest.controRegistro_Backend.dto.StudentDTO;
import com.appRest.controRegistro_Backend.model.Student;
import com.appRest.controRegistro_Backend.service.IStudentService;
import com.appRest.controRegistro_Backend.util.MapperUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/students")
@RequiredArgsConstructor
public class StudentController {

     private final IStudentService studentService;
     private final MapperUtil mapperUtil;

    @GetMapping
    public ResponseEntity<List<StudentDTO>> findAll() throws Exception{
        List<StudentDTO> list = mapperUtil.mapList(this.studentService.findAll(), StudentDTO.class, "defaultMapper");
        return ResponseEntity.ok(list);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<StudentDTO> findById(@PathVariable Integer id) throws Exception{
        StudentDTO studentDTO = mapperUtil.map(this.studentService.findById(id), StudentDTO.class, "defaultMapper");
        return ResponseEntity.ok(studentDTO);
    }

    @GetMapping(path = "/pageable")
    public ResponseEntity<Page<Student>> listPage(Pageable pageable) throws Exception{

        Page<Student> student = this.studentService.listPage(pageable);
        return ResponseEntity.ok(student);
    }

    @PostMapping()
    public ResponseEntity<Void> save (@Valid @RequestBody StudentDTO studentDTO) throws Exception{

        Student student = this.studentService.save(this.mapperUtil.map(studentDTO, Student.class, "defaultMapper"));

        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(student.getId()).toUri();
        return ResponseEntity.created(location).build();

    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Student> update (@Valid @PathVariable Integer id, @RequestBody StudentDTO studentDTO) throws Exception{

        studentDTO.setId(id);
        Student student = this.studentService.update(this.mapperUtil.map(studentDTO, Student.class, "defaultMapper"), id);

        return ResponseEntity.ok(student);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception{
        this.studentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(path = "/age")
    public ResponseEntity<List<StudentDTO>> findSortedByAge() throws Exception{
        List<StudentDTO> dto = this.mapperUtil.mapList( this.studentService.getStudentsSortedByAgeDesc(), StudentDTO.class, "defaultMapper");
        return ResponseEntity.ok(dto);
    }



}
