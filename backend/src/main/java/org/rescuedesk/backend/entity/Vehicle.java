package org.rescuedesk.backend.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    public Vehicle() { }

    public Vehicle(Crew crew, Status status, String vehicle_identification, String license_plate, VehicleType vehicle_type) {
        this.crew = crew;
        this.status = status;
        this.vehicle_identification = vehicle_identification;
        this.license_plate = license_plate;
        this.vehicle_type = vehicle_type;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "crew_id")
    private Crew crew;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String vehicle_identification;
    private String license_plate;

    @Enumerated(EnumType.STRING)
    private VehicleType vehicle_type;

    public Long getId() { return id; }

    public Crew getCrew() { return crew; }
    public void setCrew(Crew crew) { this.crew = crew; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getVehicleIdentification() { return vehicle_identification; }
    public void setVehicleIdentification(String vehicle_identification) { this.vehicle_identification = vehicle_identification; }

    public String getLicensePlate() { return license_plate; }
    public void setLicensePlate(String license_plate) { this.license_plate = license_plate; }

    public VehicleType getVehicleType() { return vehicle_type; }
    public void setVehicleType(VehicleType vehicle_type) { this.vehicle_type = vehicle_type; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle vehicle)) return false;
        return id != null && Objects.equals(id, vehicle.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}