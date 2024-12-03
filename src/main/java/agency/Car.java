package agency;
import util.TimeProvider;

public class Car implements Vehicle {
    private static final int MINIMAL_YEAR_VALUE = 1900;
    private static final int PRICE_PER_SEAT_FOR_OLD_CAR = 20;
    private static final int PRICE_PER_SEAT_FOR_NEW_CAR = 40;

    private String brand;
    private String model;
    private int productionYear;
    private int numberOfSeats;

    public Car(String brand, String model, int productionYear, int numberOfSeats) {
        if (productionYear < MINIMAL_YEAR_VALUE || productionYear > TimeProvider.currentYearValue()) {
            throw new IllegalArgumentException("Invalid production year: " + productionYear);
        }
        if (numberOfSeats < 1) {
            throw new IllegalArgumentException("Invalid number of seats: " + numberOfSeats);
        }

        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
        this.numberOfSeats = numberOfSeats;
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
    public String toString() {
        String seatInfo = numberOfSeats == 1 ? "1 seat" : numberOfSeats + " seats";
        return String.format("Car %s %s %d (%s) : %.2f€", brand, model, productionYear, seatInfo, dailyRentalPrice());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return productionYear == car.productionYear &&
                brand.equals(car.brand) &&
                model.equals(car.model);
    }

    public boolean isNew() {
        return (TimeProvider.currentYearValue() - productionYear) <= 5;
    }

    @Override
    public double dailyRentalPrice() {
        return isNew() ? PRICE_PER_SEAT_FOR_NEW_CAR * numberOfSeats : PRICE_PER_SEAT_FOR_OLD_CAR * numberOfSeats;
    }
}
