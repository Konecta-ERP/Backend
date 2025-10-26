package com.konecta.employeeservice.controller;

import com.konecta.employeeservice.dto.CreateFeedbackDto;
import com.konecta.employeeservice.dto.CreateGoalDto;
import com.konecta.employeeservice.dto.FeedbackDto;
import com.konecta.employeeservice.dto.GoalDto;
import com.konecta.employeeservice.service.PerformanceService;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PerformanceController {

  private final PerformanceService performanceService;

  @Autowired
  public PerformanceController(PerformanceService performanceService) {
    this.performanceService = performanceService;
  }

  @PostMapping("/employees/{id}/goals")
  public ResponseEntity<GoalDto> assignGoalToEmployee(
      @PathVariable Integer id,
      @RequestBody CreateGoalDto goalDto) {

    GoalDto newGoal = performanceService.assignGoal(id, goalDto);
    return new ResponseEntity<>(newGoal, HttpStatus.CREATED);
  }

  @PostMapping("/employees/{id}/feedback")
  public ResponseEntity<FeedbackDto> giveFeedbackToEmployee(
      @PathVariable Integer id,
      @RequestBody CreateFeedbackDto feedbackDto) {

    FeedbackDto newFeedback = performanceService.giveFeedback(id, feedbackDto);
    return new ResponseEntity<>(newFeedback, HttpStatus.CREATED);
  }

  @GetMapping("/employees/{id}/goals")
  public ResponseEntity<List<GoalDto>> getEmployeeGoals(@PathVariable Integer id) {
    List<GoalDto> goals = performanceService.getGoalsForEmployee(id);
    return ResponseEntity.ok(goals);
  }

  @GetMapping("/employees/{id}/feedback")
  public ResponseEntity<List<FeedbackDto>> getEmployeeFeedback(@PathVariable Integer id) {
    List<FeedbackDto> feedbacks = performanceService.getFeedbackForEmployee(id);
    return ResponseEntity.ok(feedbacks);
  }

  @DeleteMapping("/goals/{id}")
  public ResponseEntity<Void> deleteGoal(@PathVariable Integer id) {
    performanceService.deleteGoal(id);
    return ResponseEntity.noContent().build(); // Returns HTTP 204 No Content
  }

  @DeleteMapping("/feedback/{id}")
  public ResponseEntity<Void> deleteFeedback(@PathVariable Integer id) {
    performanceService.deleteFeedback(id);
    return ResponseEntity.noContent().build(); // Returns HTTP 204 No Content
  }

  // --- EXCEPTION HANDLER ---
  @ExceptionHandler(EntityNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
  }
}
