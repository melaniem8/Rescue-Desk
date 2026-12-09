package org.rescuedesk.backend;

import org.junit.jupiter.api.Test;
import org.rescuedesk.backend.controller.EmployeeController;
import org.rescuedesk.backend.controller.VehicleController;
import org.rescuedesk.backend.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BackendApplicationTests {

    @Autowired
    private EmployeeController employeeController;

    @Autowired
    private VehicleController vehicleController;

    @Test
    void contextLoads() {
    }

    @Test
    void addVehicle() {
        Employee driver = new Employee("Max", "Mustermann", Qualifications.RETTUNGSSANITÄTER, DrivingLicense.C1);
        Employee co_driver = new Employee("Anna", "Mustermann", Qualifications.NOTFALLSANITÄTER, DrivingLicense.C1);
        Employee intern = new Employee("Sebastian", "Mustermann", null, DrivingLicense.B);

        employeeController.createEmployee(driver);
        employeeController.createEmployee(co_driver);
        employeeController.createEmployee(intern);

        Crew crew = new Crew(driver, co_driver, intern);

        Vehicle rtw_01 = new Vehicle(crew, Status.SIX, "1 RTW 01", "B RD 123", VehicleType.RTW);

        vehicleController.saveVehicle(rtw_01);

        assertEquals(rtw_01, vehicleController.getVehicleById(rtw_01.getId()));
    }

    @Test
    void updateStatusOfVehicle() {
        Employee driver = new Employee("Max", "Mustermann", Qualifications.RETTUNGSSANITÄTER, DrivingLicense.C1);
        Employee co_driver = new Employee("Anna", "Mustermann", Qualifications.NOTFALLSANITÄTER, DrivingLicense.C1);
        Employee intern = new Employee("Sebastian", "Mustermann", null, DrivingLicense.B);

        employeeController.createEmployee(driver);
        employeeController.createEmployee(co_driver);
        employeeController.createEmployee(intern);

        Crew crew = new Crew(driver, co_driver, intern);

        Vehicle rtw_01 = new Vehicle(crew, Status.SIX, "1 RTW 01", "B RD 123", VehicleType.RTW);

        vehicleController.saveVehicle(rtw_01);

        rtw_01.setStatus(Status.THREE);

        vehicleController.saveVehicle(rtw_01);

        assertEquals(rtw_01, vehicleController.getVehicleById(rtw_01.getId()));
     }

    @Test
    void deleteVehicleThrowsException() {
        Employee driver = new Employee("Max", "Mustermann", Qualifications.RETTUNGSSANITÄTER, DrivingLicense.C1);
        Employee co_driver = new Employee("Anna", "Mustermann", Qualifications.NOTFALLSANITÄTER, DrivingLicense.C1);
        Employee intern = new Employee("Sebastian", "Mustermann", null, DrivingLicense.B);

        employeeController.createEmployee(driver);
        employeeController.createEmployee(co_driver);
        employeeController.createEmployee(intern);

        Crew crew = new Crew(driver, co_driver, intern);

        Vehicle rtw_01 = new Vehicle(crew, Status.SIX, "1 RTW 01", "B RD 123", VehicleType.RTW);

        vehicleController.saveVehicle(rtw_01);
        long vehicle_id = rtw_01.getId();
        vehicleController.deleteVehicle(vehicle_id);

        assertThrows(RuntimeException.class, () -> {
            vehicleController.getVehicleById(vehicle_id);
        });
    }
}
