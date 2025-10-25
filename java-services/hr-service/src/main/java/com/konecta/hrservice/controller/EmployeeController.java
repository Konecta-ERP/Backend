package com.konecta.hrservice.controller;

import com.konecta.hrservice.dto.EmployeeDetailsDto;
import com.konecta.hrservice.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

  private final EmployeeService employeeService;

  @Autowired
  public EmployeeController(EmployeeService employeeService) {
    this.employeeService = employeeService;
  }
  @GetMapping("/{id}")
  public ResponseEntity<EmployeeDetailsDto> getEmployeeById(@PathVariable Integer id) {
    EmployeeDetailsDto employeeDetails = employeeService.getEmployeeDetailsById(id);

    return ResponseEntity.ok(employeeDetails);
  }

  // This is a simple exception handler. If the service throws
  // EntityNotFoundException, this method will catch it and return
  // a clean HTTP 404 NOT FOUND response.
  @ExceptionHandler(EntityNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
  }
}
