package ua.main.logistic.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.main.logistic.model.Vehicle;
import ua.main.service.file_tools.FileReaderService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VehicleRepositoryTest {

    private VehicleRepository repository;

    @BeforeEach
    void setUp() {
        repository = new VehicleRepository();

        List<Vehicle> vehicles = FileReaderService.readVehiclesFromCSV("vehicle.csv");
        for(Vehicle v: vehicles)
            repository.add(v);
    }

    @Test
    void testFindByCapacityRange() {
        List<Vehicle> result = repository.findByCapacityRange(2, 8);

        assertEquals(3, result.size());

        assertTrue(result.stream().anyMatch(v -> v.getModel().equals("Scania")));
        assertFalse(result.stream().anyMatch(v -> v.getModel().equals("Renault")));
    }

    @Test
    void testGetTotalFleetCapacity() {
        double total = repository.getTotalFleetCapacity();

        assertEquals(31.0, total, 0.01);
    }

    @Test
    void testSortByCapacity() {
        List<Vehicle> sorted = repository.sortByCapacity();

        assertEquals(3.0, sorted.get(0).getCapacity(), 0.01);

        assertEquals(10.0, sorted.get(sorted.size() - 1).getCapacity(), 0.01);
    }
}