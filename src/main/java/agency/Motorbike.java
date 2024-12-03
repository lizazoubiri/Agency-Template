package agency;

import util.TimeProvider;

public class Motorbike extends AbstractVehicle {
    private static final int MINIMAL_CAPACITY = 50;
    private static final double PRICE_PER_UNIT_OF_CYLINDER_CAPACITY = 0.25;

    private int cylinderCapacity;

    public Motorbike(String brand, String model, int productionYear, int cylinderCapacity) {
        super(brand, model, productionYear);

        if (cylinderCapacity < MINIMAL_CAPACITY) {
            throw new IllegalArgumentException("Invalid cylinder capacity: " + cylinderCapacity);
        }

        this.cylinderCapacity = cylinderCapacity;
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
