package io.github.campones76.rentalcarmanagementsystem.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.math.BigDecimal;

public class VehicleModel {
    private final IntegerProperty id;
    private final StringProperty make;
    private final StringProperty model;
    private final StringProperty colour;  // Add colour
    private final StringProperty transmissionType;  // Add transmissionType
    private final StringProperty fuelType;  // Add fuelType
    private final StringProperty engineDisplacement;  // Add engineDisplacement
    private final IntegerProperty horsepower;  // Add horsepower
    private final IntegerProperty year;
    private final StringProperty licensePlate;
    private final StringProperty vin;  // Add vin
    private final BigDecimal dailyRate;  // Add dailyRate
    private final StringProperty status;
    private final StringProperty location;
    private final IntegerProperty categoryId;

    // Constructor
    public VehicleModel(int id, String make, String model, String colour, String transmissionType, String fuelType,
                        String engineDisplacement, int horsepower, int year, String licensePlate, String vin,
                        BigDecimal dailyRate, String status, String location, int categoryId) {
        this.id = new SimpleIntegerProperty(id);
        this.make = new SimpleStringProperty(make);
        this.model = new SimpleStringProperty(model);
        this.colour = new SimpleStringProperty(colour);
        this.transmissionType = new SimpleStringProperty(transmissionType);
        this.fuelType = new SimpleStringProperty(fuelType);
        this.engineDisplacement = new SimpleStringProperty(engineDisplacement);
        this.horsepower = new SimpleIntegerProperty(horsepower);
        this.year = new SimpleIntegerProperty(year);
        this.licensePlate = new SimpleStringProperty(licensePlate);
        this.vin = new SimpleStringProperty(vin);
        this.dailyRate = dailyRate;
        this.status = new SimpleStringProperty(status);
        this.location = new SimpleStringProperty(location);
        this.categoryId = new SimpleIntegerProperty(categoryId);
    }


    // Getter methods for all fields
    public int getId() {
        return id.get();
    }

    public String getMake() {
        return make.get();
    }

    public String getModel() {
        return model.get();
    }

    public int getYear() {
        return year.get();
    }

    public String getLicensePlate() {
        return licensePlate.get();
    }

    public String getStatus() {
        return status.get();
    }

    public String getLocation() {
        return location.get();
    }

    public String getVin() {
        return vin.get();
    }

    public String getEngineDisplacement() {
        return engineDisplacement.get();
    }

    public String getColour() {
        return colour.get();
    }

    public int getHorsepower() {
        return horsepower.get();
    }

    public BigDecimal getDailyRate() {
        return dailyRate;
    }

    public String getFuelType() {
        return fuelType.get();
    }

    public String getTransmissionType() {
        return transmissionType.get();
    }

    public int getCategoryId() {
        return categoryId.get();
    }

    // Getter and Setter methods for other properties
    public IntegerProperty idProperty() {
        return id;
    }

    public StringProperty makeProperty() {
        return make;
    }

    public StringProperty modelProperty() {
        return model;
    }

    public IntegerProperty yearProperty() {
        return year;
    }

    public StringProperty licensePlateProperty() {
        return licensePlate;
    }

    public StringProperty statusProperty() {
        return status;
    }

    public StringProperty locationProperty() {
        return location;
    }

    public StringProperty vinProperty() {
        return vin;
    }

    public StringProperty engineDisplacementProperty() {
        return engineDisplacement;
    }

    public StringProperty colourProperty() {
        return colour;
    }

    public IntegerProperty horsepowerProperty() {
        return horsepower;
    }

    public StringProperty fuelTypeProperty() {
        return fuelType;
    }

    public StringProperty transmissionTypeProperty() {
        return transmissionType;
    }

    public IntegerProperty categoryIdProperty() {
        return categoryId;
    }
}
