package org.rescuedesk.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

    public Employee() { }

    public Employee(String first_name, String last_name, Qualifications qualification, DrivingLicense driving_license) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.qualification = qualification;
        this.driving_license = driving_license;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String first_name;
    private String last_name;
    
    @Enumerated(EnumType.STRING)
    private Qualifications qualification;

    @Enumerated(EnumType.STRING)
    private DrivingLicense driving_license;

    @Column(nullable = false)
    private boolean active = true;

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Long getId() { return id; }

    public String getFirstName() { return first_name; }
    public void setFirstName(String first_name) { this.first_name = first_name; }

    public String getLastName() { return last_name; }
    public void setLastName(String last_name) { this.last_name = last_name; }

    public Qualifications getQualification() { return qualification; }
    public void setQualification(Qualifications qualification) { this.qualification = qualification; }

    public DrivingLicense getDrivingLicense() { return driving_license; }

    public void setDrivingLicense(DrivingLicense driving_license) { this.driving_license = driving_license; }
}


