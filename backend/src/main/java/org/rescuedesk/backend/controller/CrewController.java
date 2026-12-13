package org.rescuedesk.backend.controller;

import org.rescuedesk.backend.entity.Crew;
import org.rescuedesk.backend.entity.Employee;
import org.rescuedesk.backend.repository.CrewRepository;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/crews")
public class CrewController {
    private final CrewRepository crewRepository;

    // Spring übergibt das Repository automatisch (Constructor Injection)
    public CrewController(CrewRepository crewRepository) {
        this.crewRepository = crewRepository;
    }

    // Alle Einträge abrufen: GET http://localhost:8080/api/crews
    @GetMapping
    public List<Crew> getAllCrews() {
        return crewRepository.findAll();
    }

    // Eine Crew abrufen: GET http://localhost:8080/api/crews/1
    @GetMapping("/{id}")
    public Crew getCrewById(@PathVariable Long id) {
        return crewRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // Neuen Eintrag speichern: POST http://localhost:8080/api/crews
    @PostMapping
    public Crew createCrew(@RequestBody Crew crew) {
        return crewRepository.save(crew);
    }

    // Eintrag aktualisieren: PUT http://localhost:8080/api/crews/1
    @PutMapping("/{id}")
    public Crew updateCrew(@PathVariable Long id, @RequestBody Crew updatedCrew) {
        Crew crew = crewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crew nicht gefunden"));
        crew.setDriver(updatedCrew.getDriver());
        crew.setCoDriver(updatedCrew.getCoDriver());
        crew.setIntern(updatedCrew.getIntern());
        return crewRepository.save(crew);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void deleteCrew(@PathVariable("id") Long id) {
        crewRepository.findByIdAndActiveTrue(id)
                .map(crew -> {
                    crew.setActive(false);
                    return null;
                });
    }
}
