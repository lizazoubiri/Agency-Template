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

    // Ajouter un véhicule à l'agence
    public boolean add(Vehicle vehicle) {
        if (!contains(vehicle)) {
            return vehicles.add(vehicle);
        }
        return false;
    }

    // Vérifier si un véhicule est dans l'agence
    public boolean contains(Vehicle vehicle) {
        return vehicles.contains(vehicle);
    }

    // Supprimer un véhicule de l'agence
    public void remove(Vehicle vehicle) {
        if (!vehicles.remove(vehicle)) {
            throw new UnknownVehicleException(vehicle);
        }
    }

    // Obtenir la liste des véhicules disponibles
    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    // Méthode pour sélectionner des véhicules selon un critère
    public List<Vehicle> select(Predicate<Vehicle> criterion) {
        return vehicles.stream()
                .filter(criterion)
                .collect(Collectors.toList());
    }

    // Méthode pour afficher les véhicules correspondant à un critère
    public void printSelectedVehicles(Predicate<Vehicle> criterion) {
        vehicles.stream()
                .filter(criterion)
                .forEach(System.out::println);
    }

    // Vérifier si un véhicule est loué
    public boolean vehicleIsRented(Vehicle v) {
        return rentedVehicles.containsValue(v);
    }

    // Vérifier si un client loue un véhicule
    public boolean aVehicleIsRentedBy(Client client) {
        return rentedVehicles.containsKey(client);
    }

    // Louer un véhicule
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

    // Rendre un véhicule
    public void returnVehicle(Client client) {
        rentedVehicles.remove(client);
    }

    // Obtenir tous les véhicules actuellement loués
    public Collection<Vehicle> allRentedVehicles() {
        return rentedVehicles.values();
    }
}
