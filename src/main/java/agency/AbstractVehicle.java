package agency;

import util.TimeProvider;

public abstract class AbstractVehicle implements Vehicle {
    protected static final int MINIMAL_YEAR_VALUE = 1900;

    protected String brand;
    protected String model;
    protected int productionYear;

    public AbstractVehicle(String brand, String model, int productionYear) {
        if (productionYear < MINIMAL_YEAR_VALUE ||
                productionYear > TimeProvider.currentYearValue()) {
            throw new IllegalArgumentException("Invalid production year: " + productionYear);
        }

        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
    }

    @Override
    public String getBrand() {
        return this.brand;
    }

    @Override
    public String getModel() {
        return this.model;
    }

    @Override
    public int getProductionYear() {
        return this.productionYear;
    }
}



