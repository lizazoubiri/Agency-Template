package agency;

import util.TimeProvider;

public class Motorbike implements Vehicle {
    private static final int MINIMAL_YEAR_VALUE = 1900;
    private static final int MINIMAL_CAPACITY = 50;
    private static final double PRICE_PER_UNIT_OF_CYLINDER_CAPACITY = 0.25;

    private String brand;
    private String model;
    private int productionYear;
    private int cylinderCapacity;

    public Motorbike(String brand, String model, int productionYear, int cylinderCapacity) {
        if (productionYear < MINIMAL_YEAR_VALUE || productionYear > TimeProvider.currentYearValue()) {
            throw new IllegalArgumentException("Invalid production year: " + productionYear);
        }
        if (cylinderCapacity < MINIMAL_CAPACITY) {
            throw new IllegalArgumentException("Invalid cylinder capacity: " + cylinderCapacity);
        }

        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
        this.cylinderCapacity = cylinderCapacity;
    }

    @Override
    public String getBrand() {
        return brand;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public int getProductionYear() {
        return productionYear;
    }

    @Override
    public double dailyRentalPrice() {
        return PRICE_PER_UNIT_OF_CYLINDER_CAPACITY * cylinderCapacity;
    }

    @Override
    public String toString() {
        return String.format("Motorbike %s %s %d (%dcm³) : %.2f€",
                brand, model, productionYear, cylinderCapacity, dailyRentalPrice());
    }
}