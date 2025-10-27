package com.konecta.employeeservice.controller;

import com.konecta.employeeservice.dto.CreateLeaveRequestDto;
import com.konecta.employeeservice.dto.LeaveBalanceDto;
import com.konecta.employeeservice.dto.LeaveRequestDto;
import com.konecta.employeeservice.dto.UpdateLeaveStatusDto;
import com.konecta.employeeservice.service.LeaveService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LeaveController {

  private final LeaveService leaveService;

  @Autowired
  public LeaveController(LeaveService leaveService) {
    this.leaveService = leaveService;
  }

  @PostMapping("/employees/{employeeId}/leave-requests")
  public ResponseEntity<LeaveRequestDto> submitLeaveRequest(
      @PathVariable Integer employeeId,
      @RequestBody CreateLeaveRequestDto dto) {
    LeaveRequestDto newRequest = leaveService.createLeaveRequest(employeeId, dto);
    return new ResponseEntity<>(newRequest, HttpStatus.CREATED);
  }

  @PatchMapping("/leave-requests/{requestId}/status")
  public ResponseEntity<LeaveRequestDto> updateLeaveRequestStatus(
      @PathVariable Integer requestId,
      @RequestBody UpdateLeaveStatusDto dto) {
    LeaveRequestDto updatedRequest = leaveService.updateRequestStatus(requestId, dto);
    return ResponseEntity.ok(updatedRequest);
  }

  @GetMapping("/employees/{employeeId}/leave-balance")
  public ResponseEntity<LeaveBalanceDto> getEmployeeLeaveBalance(@PathVariable Integer employeeId) {
    LeaveBalanceDto balance = leaveService.getLeaveBalance(employeeId);
    return ResponseEntity.ok(balance);
  }

  @GetMapping("/employees/{employeeId}/leave-requests")
  public ResponseEntity<List<LeaveRequestDto>> getLeaveRequestsForEmployee(@PathVariable Integer employeeId) {
    List<LeaveRequestDto> requests = leaveService.getRequestsForEmployee(employeeId);
    return ResponseEntity.ok(requests);
  }

  @GetMapping("/leave-requests/{requestId}")
  public ResponseEntity<LeaveRequestDto> getLeaveRequestById(@PathVariable Integer requestId) {
    LeaveRequestDto request = leaveService.getRequestById(requestId);
    return ResponseEntity.ok(request);
  }

  @DeleteMapping("/leave-requests/{requestId}")
  public ResponseEntity<Void> deleteLeaveRequest(@PathVariable Integer requestId) {
    leaveService.deleteLeaveRequest(requestId);
    return ResponseEntity.noContent().build();
  }

  // === Exception Handlers ===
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
