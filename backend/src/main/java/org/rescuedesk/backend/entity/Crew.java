package org.rescuedesk.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "crews")
public class Crew {

    public Crew() { }

    public Crew(Employee driver, Employee co_driver, Employee intern) {
        this.driver = driver;
        this.co_driver = co_driver;
        this.intern = intern;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Employee driver;

    @ManyToOne
    private Employee co_driver;

    @ManyToOne
    private Employee intern;

    @Column(nullable = false)
    private boolean active = true;

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Long getId() { return id; }

    public Employee getDriver() { return driver; }
    public void setDriver(Employee driver) { this.driver= driver; }

    public Employee getCoDriver() { return co_driver; }
    public void setCoDriver(Employee co_driver) { this.co_driver = co_driver; }

    public Employee getIntern() { return intern; }
    public void setIntern(Employee intern) { this.intern = intern; }

}