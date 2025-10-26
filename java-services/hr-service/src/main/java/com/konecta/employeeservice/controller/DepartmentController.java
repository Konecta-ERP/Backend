package com.konecta.employeeservice.controller;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.konecta.employeeservice.dto.CreateOrUpdateDepartmentDto;
import com.konecta.employeeservice.dto.DepartmentDto;
import com.konecta.employeeservice.service.DepartmentService;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

  private final DepartmentService departmentService;

  @Autowired
  public DepartmentController(DepartmentService departmentService) {
    this.departmentService = departmentService;
  }

  @PostMapping
  public ResponseEntity<DepartmentDto> createDepartment(@RequestBody CreateOrUpdateDepartmentDto dto) {
    DepartmentDto newDepartment = departmentService.createDepartment(dto);
    return new ResponseEntity<>(newDepartment, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<DepartmentDto>> getAllDepartments() {
    List<DepartmentDto> departments = departmentService.getAllDepartments();
    return ResponseEntity.ok(departments);
  }

  @GetMapping("/{id}")
  public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable Integer id) {
    DepartmentDto department = departmentService.getDepartmentById(id);
    return ResponseEntity.ok(department);
  }

  @PutMapping("/{id}")
  public ResponseEntity<DepartmentDto> updateDepartment(@PathVariable Integer id,
      @RequestBody CreateOrUpdateDepartmentDto dto) {
    DepartmentDto updatedDepartment = departmentService.updateDepartment(id, dto);
    return ResponseEntity.ok(updatedDepartment);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteDepartment(@PathVariable Integer id) {
    departmentService.deleteDepartment(id);
    return ResponseEntity.noContent().build(); // Returns HTTP 204 No Content
  }

  @ExceptionHandler(EntityNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(IllegalStateException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public ResponseEntity<String> handleConflict(IllegalStateException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
  }
}
