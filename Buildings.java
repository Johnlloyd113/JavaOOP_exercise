class Building {
    protected String address;
    protected int floors;
    protected double totalArea;

    public Building(String address, int floors, double totalArea) {
        this.address = address;
        this.floors = floors;
        this.totalArea = totalArea;
    }

    public void showInfo() {
        System.out.println("\nAddress: " + address);
        System.out.println("Floors: " + floors);
        System.out.println("Total Area: " + totalArea + " sq. meters");
    }

    public double calculateTotalRent() {
        return 0;
    }
}

class ResidentialBuilding extends Building {
    private int apartments;
    private double rentPerApartment;

    public ResidentialBuilding(String address, int floors, double totalArea, int apartments, double rentPerApartment) {
        super(address, floors, totalArea);
        this.apartments = apartments;
        this.rentPerApartment = rentPerApartment;
    }

    @Override
    public double calculateTotalRent() {
        return apartments * rentPerApartment;
    }

    @Override
    public void showInfo() {
        System.out.println("\n=== Residential Building ===");
        super.showInfo();
        System.out.println("Number of Apartments: " + apartments);
        System.out.println("Rent per Apartment: ₱" + rentPerApartment);
        System.out.println("Total Rent: ₱" + calculateTotalRent());
    }
}

class CommercialBuilding extends Building {
    private double officeSpace; 
    private double rentPerSqM;

    public CommercialBuilding(String address, int floors, double totalArea, double officeSpace, double rentPerSqM) {
        super(address, floors, totalArea);
        this.officeSpace = officeSpace;
        this.rentPerSqM = rentPerSqM;
    }

    @Override
    public double calculateTotalRent() {
        return officeSpace * rentPerSqM;
    }

    @Override
    public void showInfo() {
        System.out.println("\n=== Commercial Building ===");
        super.showInfo();
        System.out.println("Office Space: " + officeSpace + " sq. meters");
        System.out.println("Rent per Square Meter: ₱" + rentPerSqM);
        System.out.println("Total Rent: ₱" + calculateTotalRent());
    }
}

public class Buildings{
    public static void main(String[] args) {
        ResidentialBuilding res = new ResidentialBuilding("Pine Street, Manila", 6, 2800.0, 12, 13000.0);
        res.showInfo();

        CommercialBuilding com = new CommercialBuilding("Market Avenue, Cebu", 10, 7000.0, 5000.0, 450.0);
        com.showInfo();
    }
}
