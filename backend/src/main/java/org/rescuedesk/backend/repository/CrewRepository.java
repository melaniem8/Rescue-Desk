package org.rescuedesk.backend.repository;

import org.rescuedesk.backend.entity.Crew;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CrewRepository extends JpaRepository<Crew, Long> {
    List<Crew> findByActiveTrue();
    Optional<Crew> findByIdAndActiveTrue(Long id);
}
