package agency;

public interface Vehicle {
    public String getBrand();
    public String getModel();
    public int getProductionYear();
    public double dailyRentalPrice();

    @Override
    public boolean equals(Object o);

    @Override
    public String toString();
}
