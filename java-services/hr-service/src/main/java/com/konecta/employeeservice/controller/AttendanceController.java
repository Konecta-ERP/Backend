package com.konecta.employeeservice.controller;

import com.konecta.employeeservice.dto.AttendanceRecordDto;
import com.konecta.employeeservice.service.AttendanceService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AttendanceController {

  private final AttendanceService attendanceService;

  @Autowired
  public AttendanceController(AttendanceService attendanceService) {
    this.attendanceService = attendanceService;
  }

  @PostMapping("/employees/{id}/clock-in")
  public ResponseEntity<AttendanceRecordDto> clockIn(@PathVariable Integer id) {
    AttendanceRecordDto record = attendanceService.clockIn(id);
    return ResponseEntity.ok(record);
  }

  @PostMapping("/employees/{id}/clock-out")
  public ResponseEntity<AttendanceRecordDto> clockOut(@PathVariable Integer id) {
    AttendanceRecordDto record = attendanceService.clockOut(id);
    return ResponseEntity.ok(record);
  }

  // --- Exception Handlers ---
  @ExceptionHandler(EntityNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(IllegalStateException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ResponseEntity<String> handleBadRequest(IllegalStateException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
  }
}
