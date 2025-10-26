package com.konecta.employeeservice.controller;

import jakarta.persistence.EntityNotFoundException;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.konecta.employeeservice.dto.CreateEmployeeRequestDto;
import com.konecta.employeeservice.dto.CreateFeedbackDto;
import com.konecta.employeeservice.dto.CreateGoalDto;
import com.konecta.employeeservice.dto.EmployeeDetailsDto;
import com.konecta.employeeservice.dto.FeedbackDto;
import com.konecta.employeeservice.dto.GoalDto;
import com.konecta.employeeservice.dto.UpdateEmployeeRequestDto;
import com.konecta.employeeservice.service.EmployeeService;
import com.konecta.employeeservice.service.PerformanceService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

  private final EmployeeService employeeService;
  private final PerformanceService performanceService;

  @Autowired
  public EmployeeController(EmployeeService employeeService, PerformanceService performanceService) {
    this.employeeService = employeeService;
    this.performanceService = performanceService;
  }

  @GetMapping("/{id}")
  public ResponseEntity<EmployeeDetailsDto> getEmployeeById(@PathVariable Integer id) {
    EmployeeDetailsDto employeeDetails = employeeService.getEmployeeDetailsById(id);

    return ResponseEntity.ok(employeeDetails);
  }

  @PostMapping
  public ResponseEntity<EmployeeDetailsDto> createEmployee(@RequestBody CreateEmployeeRequestDto createDto) {
    EmployeeDetailsDto newEmployee = employeeService.createEmployee(createDto);
    return new ResponseEntity<>(newEmployee, HttpStatus.CREATED);
  }

  // GET /employees/search?name=John&department=Engineering&position=Manager
  @GetMapping("/search")
  public ResponseEntity<List<EmployeeDetailsDto>> searchEmployees(
      @RequestParam(required = false) String name,
      @RequestParam(required = false) String department,
      @RequestParam(required = false) String position) {
    List<EmployeeDetailsDto> employees = employeeService.searchEmployees(name, department, position);
    return ResponseEntity.ok(employees);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<EmployeeDetailsDto> updateEmployee(
      @PathVariable Integer id,
      @RequestBody UpdateEmployeeRequestDto updateDto) {
    EmployeeDetailsDto updatedEmployee = employeeService.updateEmployee(id, updateDto);
    return ResponseEntity.ok(updatedEmployee);
  }

  @PostMapping("/{id}/goals")
  public ResponseEntity<GoalDto> assignGoalToEmployee(
      @PathVariable Integer id,
      @RequestBody CreateGoalDto goalDto) {

    GoalDto newGoal = performanceService.assignGoal(id, goalDto);
    return new ResponseEntity<>(newGoal, HttpStatus.CREATED);
  }

  @PostMapping("/{id}/feedback")
  public ResponseEntity<FeedbackDto> giveFeedbackToEmployee(
      @PathVariable Integer id,
      @RequestBody CreateFeedbackDto feedbackDto) {

    FeedbackDto newFeedback = performanceService.giveFeedback(id, feedbackDto);
    return new ResponseEntity<>(newFeedback, HttpStatus.CREATED);
  }

  // This is a simple exception handler. If the service throws
  // EntityNotFoundException, this method will catch it and return
  // a clean HTTP 404 NOT FOUND response.
  @ExceptionHandler(EntityNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
  }

  // This is a simple exception handler. If the service throws
  // IllegalArgumentException, this method will catch it and return
  // a clean HTTP 400 BAD REQUEST response.
  @ExceptionHandler(IllegalArgumentException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ResponseEntity<String> handleBadRequest(IllegalArgumentException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
  }
}
