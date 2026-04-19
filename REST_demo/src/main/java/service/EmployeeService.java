package service;

import model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee updateEmployee(Long id, Employee employee) {
        employee.getId(id);
        return employeeRepository.save(employee);
    }
}
