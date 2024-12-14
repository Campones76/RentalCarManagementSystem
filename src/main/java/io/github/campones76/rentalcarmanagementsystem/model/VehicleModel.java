package io.github.campones76.rentalcarmanagementsystem.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class VehicleModel {
    private final IntegerProperty id;
    private final StringProperty make;
    private final StringProperty model;
    private final IntegerProperty year;
    private final StringProperty licensePlate;
    private final StringProperty status;
    private final StringProperty location;

    public VehicleModel(int id, String make, String model, int year, String licensePlate, String status, String location) {
        this.id = new SimpleIntegerProperty(id);
        this.make = new SimpleStringProperty(make);
        this.model = new SimpleStringProperty(model);
        this.year = new SimpleIntegerProperty(year);
        this.licensePlate = new SimpleStringProperty(licensePlate);
        this.status = new SimpleStringProperty(status);
        this.location = new SimpleStringProperty(location);

    }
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
}

