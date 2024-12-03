package agency;

public class UnknownVehicleException extends RuntimeException {
    private Vehicle vehicle;

    public UnknownVehicleException(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public String getMessage() {
        return "The vehicle " + vehicle.toString() + " is not in the agency.";
    }
}