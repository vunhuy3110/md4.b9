package com.example.session09.controller;

import com.example.session09.model.dto.EmployeeCreateDTO;
import com.example.session09.model.dto.EmployeeUploadImageDTO;
import com.example.session09.model.entity.Employee;
import com.example.session09.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<?> addEmployee(@Valid @RequestBody EmployeeCreateDTO employeeCreateDTO) {
        return employeeService.add(employeeCreateDTO);
    }

    @PutMapping("/{id}/avatar")
    public ResponseEntity<Employee> updateAvatar(@PathVariable long id , @ModelAttribute EmployeeUploadImageDTO dto){
        return new ResponseEntity<>(employeeService.updateAvatar(id, dto.getImage()), HttpStatus.OK);
    }
}
