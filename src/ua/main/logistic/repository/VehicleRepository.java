package ua.main.logistic.repository;

import ua.main.logistic.model.Vehicle;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;


public class VehicleRepository extends GenericRepository<Vehicle> {

    private static final Logger LOGGER = Logger.getLogger(VehicleRepository.class.getName());

    public VehicleRepository() {
        super(Vehicle::getLicensePlate);
    }

    public List<Vehicle> sortByCapacity() {
        LOGGER.info("Сортування транспорту за вантажопідйомністю...");

        List<Vehicle> vehicles = getAll();

        return vehicles.stream()
                .sorted(Vehicle.BY_CAPACITY)
                .collect(Collectors.toList());
    }


    public List<Vehicle> sortByModelDesc() {
        LOGGER.info("Сортування транспорту за моделлю (DESC)...");
        List<Vehicle> vehicles = getAll();

        return vehicles.stream()
                .sorted(Vehicle.BY_MODEL.reversed())
                .collect(Collectors.toList());
    }

    public List<Vehicle> findByCapacityRange(double min, double max) {
        LOGGER.info(String.format("Пошук авто з вантажопідйомністю від %.2f до %.2f", min, max));

        return getAll().stream()
                .filter(v -> v.getCapacity() >= min && v.getCapacity() <= max)
                .collect(Collectors.toList());
    }

    public double getTotalFleetCapacity() {
        LOGGER.info("Підрахунок загальної вантажопідйомності...");

        return getAll().stream()
                .map(Vehicle::getCapacity)
                .reduce(0.0, Double::sum);
    }

    public List<String> getUniqueModels() {
        LOGGER.info("Отримання списку унікальних моделей...");
        return getAll().stream()
                .map(Vehicle::getModel)
                .distinct()
                .collect(Collectors.toList());
    }

}