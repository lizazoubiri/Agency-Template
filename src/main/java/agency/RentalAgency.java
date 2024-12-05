package agency;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class RentalAgency {
    private List<Vehicle> vehicles;
    private List<Vehicle> rentedVehicles;
    private List<Client> clientsRenting;

    public RentalAgency() {
        this.vehicles = new ArrayList<>();
        this.rentedVehicles = new ArrayList<>();
        this.clientsRenting = new ArrayList<>();
    }

    public boolean add(Vehicle vehicle) {
        if (!contains(vehicle)) {
            return vehicles.add(vehicle);
        }
        return false;
    }

    public boolean contains(Vehicle vehicle) {
        return vehicles.contains(vehicle);
    }

    public void remove(Vehicle vehicle) {
        if (!vehicles.remove(vehicle)) {
            throw new UnknownVehicleException(vehicle);
        }
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public List<Vehicle> select(Predicate<Vehicle> criterion) {
        return vehicles.stream()
                .filter(criterion)
                .collect(Collectors.toList());
    }

    public void printSelectedVehicles(Predicate<Vehicle> criterion) {
        vehicles.stream()
                .filter(criterion)
                .forEach(System.out::println);
    }

    public double rentVehicle(Client client, Vehicle vehicle) {
        if (!vehicles.contains(vehicle)) {
            throw new UnknownVehicleException(vehicle);
        }
        if (clientsRenting.contains(client)) {
            throw new IllegalStateException("Client is already renting a vehicle");
        }
        if (rentedVehicles.contains(vehicle)) {
            throw new IllegalStateException("Vehicle is already rented");
        }
        rentedVehicles.add(vehicle);
        clientsRenting.add(client);
        return vehicle.dailyRentalPrice();
    }

    public List<Vehicle> allRentedVehicles() {
        return new ArrayList<>(rentedVehicles);
    }
}
