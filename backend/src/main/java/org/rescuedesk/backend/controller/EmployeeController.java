package org.rescuedesk.backend.controller;

import org.rescuedesk.backend.entity.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.rescuedesk.backend.repository.EmployeeRepository;
import org.springframework.web.server.ResponseStatusException;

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
        return employeeRepository.findByActiveTrue();
    }

    // Einen Mitarbeiter abrufen: GET http://localhost:8080/api/employees/1
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // Neuen Eintrag speichern: POST http://localhost:8080/api/employees
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // Eintrag aktualisieren: PUT http://localhost:8080/api/employees/1
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee updatedEmployee) {
        Employee employee = employeeRepository.getReferenceById(id);
        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setQualification(updatedEmployee.getQualification());
        employee.setDrivingLicense(updatedEmployee.getDrivingLicense());
        return employeeRepository.save(employee);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void deleteEmployee(@PathVariable("id") Long id) {
        employeeRepository.findByIdAndActiveTrue(id)
                .map(employee -> {
                    employee.setActive(false);
                    return null;
                });
    }


    /*
    // Eintrag per ID löschen: DELETE http://localhost:8080/api/employees/1
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable("id") Long id) {
        if (employeeRepository.existsById(id)) employeeRepository.deleteById(id);
    }*/
}
