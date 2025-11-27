package ua.main;

import ua.main.logistic.model.*;
import ua.main.logistic.repository.DriverRepository;  // <--- ЗМІНА: Використовуємо новий репо
import ua.main.logistic.repository.VehicleRepository; // <--- ЗМІНА: Використовуємо новий репо
import ua.main.service.file_tools.FileReaderService;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger("ua.main");
    static {
        LOGGER.setLevel(Level.INFO);
        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL);
        LOGGER.addHandler(handler);
        LOGGER.setUseParentHandlers(false);
    }

    public static void main(String[] args) {

        System.out.println(">---Створення специфічних репозиторіїв---<");

        DriverRepository driverRepo = new DriverRepository();
        VehicleRepository vehicleRepo = new VehicleRepository();

        List<Driver> drivers = FileReaderService.readDriversFromCSV("driver.csv");
        List<Vehicle> vehicles = FileReaderService.readVehiclesFromCSV("vehicle.csv");

        System.out.println("\n>--- Додавання елементів ---<");
        for(Driver d: drivers)
            driverRepo.add(d);

        for(Vehicle v: vehicles)
            vehicleRepo.add(v);

        System.out.println("\n>--- Початковий список водіїв (як завантажено) ---<");
        driverRepo.getAll().forEach(System.out::println);

        System.out.println("\n>--- Початковий список транспорту (як завантажено) ---<");
        vehicleRepo.getAll().forEach(System.out::println);

        System.out.println("\n>--- STREAM API FILTER ---<");

        String name_part = "O";
        System.out.printf("Водії з %s в імені: \n", name_part);
        driverRepo.findByNameContains(name_part).forEach(System.out::println);

        System.out.println("Всі ліцензії:");
        System.out.println(driverRepo.getAllLicenseNumbers());

        System.out.println("Авто вантажопідйомністю 1000 - 5000:");
        vehicleRepo.findByCapacityRange(1000, 5000).forEach(System.out::println);

        System.out.println("\n>--- REDUCE ---<");
        System.out.println("Загальна вантажопідйомність автопарку: " + vehicleRepo.getTotalFleetCapacity());

        System.out.println("\n>--- PERFORMANCE: Stream vs ParallelStream ---<");
        performanceTest();
    }

    public static void performanceTest() {
        List<Integer> largeList = new ArrayList<>();
        for(int i = 0; i < 1_000_000; i++)
            largeList.add(i);

        long start = System.currentTimeMillis();
        long count1 = largeList.stream()
                .filter(i -> i % 2 == 0)
                .map(Math::sqrt)
                .count();
        long end = System.currentTimeMillis();
        System.out.println("Sequential Stream Time: " + (end - start) + "ms");

        start = System.currentTimeMillis();
        long count2 = largeList.parallelStream()
                .filter(i -> i % 2 == 0)
                .map(Math::sqrt)
                .count();
        end = System.currentTimeMillis();
        System.out.println("Parallel Stream Time:   " + (end - start) + "ms");
    }
}