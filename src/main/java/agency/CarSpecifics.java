package agency;

import util.TimeProvider;

public class CarSpecifics implements VehiclesSpecifics {
    private int numberOfSeats;
    private static final int PRICE_PER_SEAT_FOR_NEW_CAR = 40;
    private static final int PRICE_PER_SEAT_FOR_OLD_CAR = 20;
    private int productionYear;

    public CarSpecifics(int numberOfSeats, int productionYear) {
        if (numberOfSeats < 1) {
            throw new IllegalArgumentException("Invalid number of seats: " + numberOfSeats);
        }
        this.numberOfSeats = numberOfSeats;
        this.productionYear = productionYear;
    }

    @Override
    public double calculateDailyRentalPrice() {
        return isNew() ? PRICE_PER_SEAT_FOR_NEW_CAR * numberOfSeats : PRICE_PER_SEAT_FOR_OLD_CAR * numberOfSeats;
    }

    @Override
    public String getSpecificDetails() {
        return numberOfSeats + (numberOfSeats == 1 ? " seat" : " seats");
    }

    private boolean isNew() {
        return (TimeProvider.currentYearValue() - productionYear) <= 5;
    }
}

