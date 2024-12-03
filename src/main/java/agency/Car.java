package agency;
import util.TimeProvider;

public class Car extends AbstractVehicle {
    private static final int PRICE_PER_SEAT_FOR_NEW_CAR = 40;
    private static final int PRICE_PER_SEAT_FOR_OLD_CAR = 20;

    private int numberOfSeats;

    public Car(String brand, String model, int productionYear, int numberOfSeats) {
        super(brand, model, productionYear);

        if (numberOfSeats < 1) {
            throw new IllegalArgumentException("Invalid number of seats: " + numberOfSeats);
        }

        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public double dailyRentalPrice() {
        return isNew() ?
                PRICE_PER_SEAT_FOR_NEW_CAR * numberOfSeats :
                PRICE_PER_SEAT_FOR_OLD_CAR * numberOfSeats;
    }

    public boolean isNew() {
        return (TimeProvider.currentYearValue() - productionYear) <= 5;
    }

    @Override
    public String toString() {
        String seatInfo = numberOfSeats == 1 ? "1 seat" : numberOfSeats + " seats";
        return String.format("Car %s %s %d (%s) : %.2f€",
                brand, model, productionYear, seatInfo, dailyRentalPrice());
    }
}