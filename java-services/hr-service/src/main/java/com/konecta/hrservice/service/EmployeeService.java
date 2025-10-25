package com.konecta.hrservice.service;

import com.konecta.hrservice.dto.EmployeeDetailsDto;
import com.konecta.hrservice.entity.Employee;
import com.konecta.hrservice.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeDetailsDto getEmployeeDetailsById(Integer id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));

        return convertToDto(employee);
    }

    private EmployeeDetailsDto convertToDto(Employee employee) {
        EmployeeDetailsDto dto = new EmployeeDetailsDto();

        // Map fields from Employee entity
        dto.setEmployeeId(employee.getId());
        dto.setPositionTitle(employee.getPositionTitle());
        dto.setHireDate(employee.getHireDate());
        dto.setSalaryGross(employee.getSalaryGross());
        dto.setSalaryNet(employee.getSalaryNet());

        // Map fields from the related User entity
        if (employee.getUser() != null) {
            dto.setUserId(employee.getUser().getId());
            dto.setEmail(employee.getUser().getEmail());
            dto.setFirstName(employee.getUser().getFirstName());
            dto.setLastName(employee.getUser().getLastName());
            dto.setPhoneNumber(employee.getUser().getPhoneNumber());
        }

        // Map fields from the related Department entity
        if (employee.getDepartment() != null) {
            dto.setDepartmentName(employee.getDepartment().getName());
        }

        return dto;
    }
}
