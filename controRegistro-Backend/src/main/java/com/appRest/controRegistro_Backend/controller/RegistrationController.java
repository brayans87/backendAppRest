package com.appRest.controRegistro_Backend.controller;

import com.appRest.controRegistro_Backend.dto.RegistrationDTO;
import com.appRest.controRegistro_Backend.model.Registration;
import com.appRest.controRegistro_Backend.model.Student;
import com.appRest.controRegistro_Backend.service.IRegistrationService;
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
import java.util.Map;

@RestController
@RequestMapping(path = "/registrations")
@RequiredArgsConstructor
public class RegistrationController {

    private final IRegistrationService registrationService;
    private final MapperUtil mapperUtil;

    @GetMapping
    public ResponseEntity<List<RegistrationDTO>> findAll() throws Exception {

        List<RegistrationDTO> list = mapperUtil.mapList(this.registrationService.findAll(), RegistrationDTO.class, "defaultMapper");

        return ResponseEntity.ok(list);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<RegistrationDTO> findById(@PathVariable("id") Integer id) throws Exception {

        RegistrationDTO dto = mapperUtil.map(this.registrationService.findById(id), RegistrationDTO.class, "defaultMapper");

        return ResponseEntity.ok(dto);
    }

    @GetMapping(path = "/pageable")
    public ResponseEntity<Page<Registration>> listPage(Pageable pageable) throws Exception {

        Page<Registration> page = this.registrationService.listPage(pageable);

        return ResponseEntity.ok(page);
    }

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody RegistrationDTO dto) throws Exception {
;
        Registration entity = this.registrationService.save(this.mapperUtil.map(dto, Registration.class, "defaultMapper"));

        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(entity.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Registration> update(@Valid @PathVariable("id") Integer id, @RequestBody RegistrationDTO dto) throws Exception {
        dto.setId(id);
        Registration entity = this.registrationService.update(mapperUtil.map(dto, Registration.class, "defaultMapper"), id);

        return ResponseEntity.ok(entity);

    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception {
        this.registrationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(path = "/course-student")
    public ResponseEntity<Map<String, List<String>>> findCourseRegistrationAndStudent() throws Exception {

        return ResponseEntity.ok(this.registrationService.getCourseRegistrationAndStudent());

    }



}
