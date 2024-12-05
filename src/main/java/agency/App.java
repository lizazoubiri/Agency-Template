package agency;

import java.util.List;

public class App {
  public static void main(String[] args) {

    Client client1 = new Client("John", "Doe", 1985);
    Client client2 = new Client("Jane", "Smith", 1992);
    Client client3 = new Client("Emma", "Brown", 1990);

    System.out.println("Clients créés :");
    System.out.println(client1);
    System.out.println(client2);
    System.out.println(client3);

    Car vehicle1 = new Car("Toyota", "Corolla", 2020, 50);
    Car vehicle2 = new Car("Ford", "Focus", 2021, 60);
    Car vehicle3 = new Car("Honda", "Civic", 2019, 45);

    System.out.println("\nVéhicules créés :");
    System.out.println(vehicle1);
    System.out.println(vehicle2);
    System.out.println(vehicle3);

    RentalAgency agency = new RentalAgency();

    agency.add(vehicle1);
    agency.add(vehicle2);
    agency.add(vehicle3);

    System.out.println("\nVéhicules disponibles dans l'agence :");
    List<Vehicle> availableVehicles = agency.getVehicles();
    availableVehicles.forEach(System.out::println);

    System.out.println("\nTentative de location :");
    try {
      double price = agency.rentVehicle(client1, vehicle1);
      System.out.println(client1.getFirstName() + " a loué " + vehicle1.getBrand() + " pour " + price + "€ par jour.");
    } catch (Exception e) {
      System.err.println("Erreur : " + e.getMessage());
    }

    System.out.println("\nVérification si le véhicule est loué :");
    System.out.println("Vehicle1 loué ? " + agency.vehicleIsRented(vehicle1));

    System.out.println("\nTentative de relouer un véhicule déjà loué :");
    try {
      agency.rentVehicle(client2, vehicle1);
    } catch (Exception e) {
      System.err.println("Erreur : " + e.getMessage());
    }

    System.out.println("\nRetour du véhicule par " + client1.getFirstName());
    agency.returnVehicle(client1);

    System.out.println("Vehicle1 loué ? " + agency.vehicleIsRented(vehicle1));

    System.out.println("\nVéhicules actuellement loués :");
    agency.allRentedVehicles().forEach(System.out::println);
  }
}
