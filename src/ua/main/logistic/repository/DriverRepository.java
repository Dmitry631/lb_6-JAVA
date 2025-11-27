package ua.main.logistic.repository;

import ua.main.logistic.model.Driver;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class DriverRepository extends GenericRepository<Driver> { // <--- Успадкування
    private static final Logger LOGGER = Logger.getLogger(DriverRepository.class.getName());

    public DriverRepository() {
        super(Driver::licenseNumber);
    }

    public List<Driver> sortByLastName() {
        LOGGER.info("Сортування водіїв за прізвищем...");

        List<Driver> drivers = getAll();

        return drivers.stream()
                .sorted(Driver.BY_LAST_NAME)
                .collect(Collectors.toList());
    }

    public List<Driver> sortByFirstName() {
        LOGGER.info("Сортування водіїв за іменем...");
        List<Driver> drivers = getAll();


        return drivers.stream()
                .sorted((d1, d2) -> d1.firstName().compareTo(d2.firstName()))
                .collect(Collectors.toList());
    }

    public List<Driver> sortByLastNameDesc() {
        LOGGER.info("Сортування водіїв за прізвищем (DESC)...");
        List<Driver> drivers = getAll();

        return drivers.stream()
                .sorted(Driver.BY_LAST_NAME.reversed())
                .collect(Collectors.toList());
    }

    public List<Driver> findByNameContains(String searchString) {
        LOGGER.info("Пошук водіїв за запитом: " + searchString);

        return getAll().stream()
                .filter(d -> d.firstName().contains(searchString) || d.lastName().contains(searchString))
                .collect(Collectors.toList());
    }

    public List<String> getAllLicenseNumbers() {
        LOGGER.info("Отримання списку ліцензій...");

        return getAll().stream()
                .map(Driver::licenseNumber)
                .collect(Collectors.toList());
    }

    public Optional<Driver> findFirstByStartingLetter(String letter) {
        LOGGER.info("Пошук першого водія на літеру: " + letter);

        return getAll().stream()
                .filter(d -> d.lastName().startsWith(letter))
                .findFirst();
    }
}
