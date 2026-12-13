package org.rescuedesk.backend.controller;

import jakarta.persistence.EntityNotFoundException;
import org.rescuedesk.backend.entity.Crew;
import org.rescuedesk.backend.entity.Vehicle;
import org.rescuedesk.backend.repository.CrewRepository;
import org.springframework.web.bind.annotation.*;
import org.rescuedesk.backend.repository.VehicleRepository;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleRepository vehicleRepository;
    private final CrewRepository crewRepository;

    // Spring übergibt das Repository automatisch (Constructor Injection)
    public VehicleController(VehicleRepository vehicleRepository, CrewRepository crewRepository) {
        this.vehicleRepository = vehicleRepository;
        this.crewRepository = crewRepository;
    }

    // Alle Einträge abrufen: GET http://localhost:8080/api/vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @GetMapping("{id}")
    public Vehicle getVehicleById(@PathVariable long id) { return vehicleRepository.findById(id) .orElseThrow(() -> new RuntimeException("Vehicle not found")); }

    // Neuen Eintrag speichern: POST http://localhost:8080/api/vehicles
    @PostMapping
    public Vehicle saveVehicle(@RequestBody Vehicle vehicle) {
        if (vehicle.getCrew() != null && vehicle.getCrew().getId() != null) {
            Crew managedCrew = crewRepository.findById(vehicle.getCrew().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Crew nicht gefunden"));
            vehicle.setCrew(managedCrew);
        }
        return vehicleRepository.save(vehicle);
    }

    // Eintrag aktualisieren: PUT http://localhost:8080/api/vehicles/1
    @PutMapping("/{id}")
    public Vehicle updateVehicle(@PathVariable Long id, @RequestBody Vehicle updatedVehicle) {
        Crew crew = crewRepository.getReferenceById(updatedVehicle.getCrew().getId());
        Vehicle vehicle = vehicleRepository.getReferenceById(id);
        vehicle.setCrew(crew);
        vehicle.setStatus(updatedVehicle.getStatus());
        vehicle.setVehicleIdentification(updatedVehicle.getVehicleIdentification());
        vehicle.setLicensePlate(updatedVehicle.getLicensePlate());
        vehicle.setVehicleType(updatedVehicle.getVehicleType());
        crewRepository.save(crew);
        return vehicleRepository.save(vehicle);
    }

    // Eintrag per ID löschen: DELETE http://localhost:8080/api/vehicles/1
    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable Long id) {
        vehicleRepository.deleteById(id);
    }
}
