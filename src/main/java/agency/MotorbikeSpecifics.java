package agency;

public class MotorbikeSpecifics implements VehiclesSpecifics {
    private int cylinderCapacity;
    private static final int MINIMAL_CAPACITY = 50;
    private static final double PRICE_PER_UNIT_OF_CYLINDER_CAPACITY = 0.25;

    public MotorbikeSpecifics(int cylinderCapacity) {
        if (cylinderCapacity < MINIMAL_CAPACITY) {
            throw new IllegalArgumentException("Invalid cylinder capacity: " + cylinderCapacity);
        }
        this.cylinderCapacity = cylinderCapacity;
    }

    @Override
    public double calculateDailyRentalPrice() {
        return PRICE_PER_UNIT_OF_CYLINDER_CAPACITY * cylinderCapacity;
    }

    @Override
    public String getSpecificDetails() {
        return cylinderCapacity + "cm³";
    }
}
