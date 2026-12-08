package org.rescuedesk.backend.controller;

import org.rescuedesk.backend.entity.Employee;
import org.springframework.web.bind.annotation.*;
import org.rescuedesk.backend.repository.EmployeeRepository;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeRepository employeeRepository;

    // Spring übergibt das Repository automatisch (Constructor Injection)
    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Alle Einträge abrufen: GET http://localhost:8080/api/employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Neuen Eintrag speichern: POST http://localhost:8080/api/employees
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // Eintrag per ID löschen: DELETE http://localhost:8080/api/employees/1
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeRepository.deleteById(id);
    }
}
