package agency;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class RentalAgency {
    private List<Vehicle> vehicles;
    private Map<Client, Vehicle> rentedVehicles;

    public RentalAgency() {
        this.vehicles = new ArrayList<>();
        this.rentedVehicles = new HashMap<>();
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

    public boolean vehicleIsRented(Vehicle v) {
        return rentedVehicles.containsValue(v);
    }

    public boolean aVehicleIsRentedBy(Client client) {
        return rentedVehicles.containsKey(client);
    }

    public double rentVehicle(Client client, Vehicle vehicle) {
        if (!vehicles.contains(vehicle)) {
            throw new UnknownVehicleException(vehicle);
        }
        if (rentedVehicles.containsKey(client)) {
            throw new IllegalStateException("Client is already renting a vehicle");
        }
        if (rentedVehicles.containsValue(vehicle)) {
            throw new IllegalStateException("Vehicle is already rented");
        }
        rentedVehicles.put(client, vehicle);
        return vehicle.dailyRentalPrice();
    }

    public void returnVehicle(Client client) {
        rentedVehicles.remove(client);
    }

    public Collection<Vehicle> allRentedVehicles() {
        return rentedVehicles.values();
    }
}
