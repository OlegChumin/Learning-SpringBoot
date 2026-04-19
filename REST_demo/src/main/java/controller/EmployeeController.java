package controller;

import model.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController

public class EmployeeController {
    private List<Employee> employees = new ArrayList<>();

    @PostMapping("/employee/v2")
    public ResponseEntity<String> addEmployee(@RequestBody Employee employee) {
        employees.add(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body("Employee added OK");
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<String> updateSalary(@PathVariable int id, @RequestParam double salary) {
        Employee employee = employees.stream().filter(el -> el.getId() == id).findFirst().orElse(null);
        if (employee != null) {
            employee.setSalary(salary);
            return ResponseEntity.ok("Salary's been updated.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employees);
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<String> deleteEmployeeBuyId(@PathVariable int id) {
        boolean isRemoved = employees.removeIf(el -> el.getId() == id);

        if(isRemoved) {
            return ResponseEntity.ok("Employee's deleted.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
