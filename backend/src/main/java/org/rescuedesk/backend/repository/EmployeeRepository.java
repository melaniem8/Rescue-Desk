package org.rescuedesk.backend.repository;

import org.rescuedesk.backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByActiveTrue();
    Optional<Employee> findByIdAndActiveTrue(Long id);
}
