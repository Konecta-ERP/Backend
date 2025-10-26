package com.konecta.hrservice.service;

import com.konecta.hrservice.dto.CreateOrUpdateDepartmentDto;
import com.konecta.hrservice.dto.DepartmentDto;
import com.konecta.hrservice.entity.Department;
import com.konecta.hrservice.entity.Employee;
import com.konecta.hrservice.repository.DepartmentRepository;
import com.konecta.hrservice.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

  private final DepartmentRepository departmentRepository;
  private final EmployeeRepository employeeRepository;

  @Autowired
  public DepartmentService(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
    this.departmentRepository = departmentRepository;
    this.employeeRepository = employeeRepository;
  }

  public List<DepartmentDto> getAllDepartments() {
    return departmentRepository.findAll().stream()
        .map(this::convertToDto)
        .collect(Collectors.toList());
  }

  public DepartmentDto getDepartmentById(Integer id) {
    Department department = departmentRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));
    return convertToDto(department);
  }

  @Transactional
  public DepartmentDto createDepartment(CreateOrUpdateDepartmentDto dto) {
    Department department = new Department();
    department.setName(dto.getName());

    if (dto.getManagerId() != null) {
      Employee manager = employeeRepository.findById(dto.getManagerId())
          .orElseThrow(() -> new EntityNotFoundException(
              "Manager (Employee) not found with id: " + dto.getManagerId()));
      department.setManager(manager);
    }

    Department savedDepartment = departmentRepository.save(department);
    return convertToDto(savedDepartment);
  }

  @Transactional
  public DepartmentDto updateDepartment(Integer id, CreateOrUpdateDepartmentDto dto) {
    Department department = departmentRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));

    department.setName(dto.getName());

    if (dto.getManagerId() != null) {
      Employee manager = employeeRepository.findById(dto.getManagerId())
          .orElseThrow(() -> new EntityNotFoundException(
              "Manager (Employee) not found with id: " + dto.getManagerId()));
      department.setManager(manager);
    } else {
      department.setManager(null); // Allow setting manager to null
    }

    Department updatedDepartment = departmentRepository.save(department);
    return convertToDto(updatedDepartment);
  }

  @Transactional
  public void deleteDepartment(Integer id) {
    Department department = departmentRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));

    // Basic check to prevent deleting a department with employees
    if (department.getEmployees() != null && !department.getEmployees().isEmpty()) {
      throw new IllegalStateException(
          "Cannot delete department. It has " + department.getEmployees().size() + " employees.");
    }

    departmentRepository.delete(department);
  }

  private DepartmentDto convertToDto(Department department) {
    DepartmentDto dto = new DepartmentDto();
    dto.setId(department.getId());
    dto.setName(department.getName());
    if (department.getManager() != null) {
      dto.setManagerId(department.getManager().getId());
      if (department.getManager().getUser() != null) {
        dto.setManagerName(department.getManager().getUser().getFirstName() + " "
            + department.getManager().getUser().getLastName());
      }
    }
    return dto;
  }
}
