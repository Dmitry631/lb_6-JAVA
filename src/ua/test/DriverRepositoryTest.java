package ua.test;

import ua.main.logistic.model.Driver;
import ua.main.logistic.repository.DriverRepository;
import ua.main.logistic.repository.GenericRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import ua.main.service.file_tools.FileReaderService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


class DriverRepositoryTest {

    private DriverRepository repository;

    @BeforeEach
    void setUp() {
        System.out.println("Ініціалізація даних для тесту...");
        repository = new DriverRepository();

        List<Driver> drivers = FileReaderService.readDriversFromCSV("driver.csv");
        for (Driver d: drivers)
            repository.add(d);

    }

    @Test
    void testFindByNameContains() {
        repository.add(new Driver("Test", "Test", "RR0000"));

        List<Driver> result = repository.findByNameContains("Test");

        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    @Test
    void testGetAllLicenseNumbers() {
        List<String> licenses = repository.getAllLicenseNumbers();
        assertNotNull(licenses);
    }
}
