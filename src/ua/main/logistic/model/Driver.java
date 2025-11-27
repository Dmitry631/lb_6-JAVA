package ua.main.logistic.model;

import java.util.Comparator;
import ua.main.service.util.Utils;

public record Driver(String firstName, String lastName, String licenseNumber) implements CSVWritable, Comparable<Driver>{
    public Driver{
        if(!Utils.checkNamedData(firstName))
            throw new IllegalArgumentException("Incorrect name");
        if(!Utils.checkString(licenseNumber))
            throw new IllegalArgumentException("Empty licenseNumber");
    }

    public String toCSV(){
        return firstName + "," + lastName + "," + licenseNumber;
    }

    @Override
    public int compareTo(Driver other){
        return this.licenseNumber.compareTo(other.licenseNumber);
    }

    public static final Comparator<Driver> BY_FIRST_NAME = Comparator.comparing(Driver::firstName);
    public static final Comparator<Driver> BY_LAST_NAME = Comparator.comparing(Driver::lastName);
}
