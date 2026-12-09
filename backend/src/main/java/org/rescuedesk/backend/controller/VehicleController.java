package org.rescuedesk.backend.controller;

import org.rescuedesk.backend.entity.Vehicle;
import org.springframework.web.bind.annotation.*;
import org.rescuedesk.backend.repository.VehicleRepository;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleRepository vehicleRepository;

    // Spring übergibt das Repository automatisch (Constructor Injection)
    public VehicleController(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Alle Einträge abrufen: GET http://localhost:8080/api/vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @GetMapping("/vehicles/{id}")
    public Vehicle getVehicleById(@PathVariable long id) { return vehicleRepository.findById(id) .orElseThrow(() -> new RuntimeException("Vehicle not found")); }

    // Neuen Eintrag speichern: POST http://localhost:8080/api/vehicles
    @PostMapping
    public Vehicle createVehicle(@RequestBody Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Eintrag per ID löschen: DELETE http://localhost:8080/api/vehicles/1
    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable Long id) {
        vehicleRepository.deleteById(id);
    }
}
