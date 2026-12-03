package net.javaguides.ems_backend.service;

import net.javaguides.ems_backend.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    //Metodo para insercion Masiva
    List<EmployeeDto>createEmployee(List<EmployeeDto>employees);

    EmployeeDto getEmployeeById(Long employeeId);
    List<EmployeeDto>getAllEmployees();
    //
    EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee);

    //
    void deleteEmployee(Long employeeId);
}
