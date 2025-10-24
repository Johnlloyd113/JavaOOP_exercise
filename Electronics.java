class ElectronicProduct {
    protected String productID;
    protected String name;
    protected double price;

  
    public ElectronicProduct(String productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    public void applyDiscount(double discountRate) {
        if (discountRate > 0 && discountRate <= 100) {
            double discountAmount = price * (discountRate / 100);
            price -= discountAmount;
            System.out.println("Discount of " + discountRate + "% applied. New price: ₱" + price);
        } else {
            System.out.println("Invalid discount rate.");
        }
    }

    
    public void displayDetails() {
        System.out.println("\n=== Product Details ===");
        System.out.println("Product ID: " + productID);
        System.out.println("Product Name: " + name);
        System.out.println("Price: ₱" + price);
    }
}


class WashingMachine extends ElectronicProduct {
    private int warrantyPeriod;

    public WashingMachine(String productID, String name, double price, int warrantyPeriod) {
        super(productID, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    
    public void extendWarranty(int additionalYears) {
        if (additionalYears > 0) {
            warrantyPeriod += additionalYears;
            System.out.println("Warranty extended by " + additionalYears + " years. Total warranty: " + warrantyPeriod + " years.");
        } else {
            System.out.println("Invalid warranty extension.");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("\n=== Washing Machine Details ===");
        System.out.println("Product ID: " + productID);
        System.out.println("Name: " + name);
        System.out.println("Price: ₱" + price);
        System.out.println("Warranty Period: " + warrantyPeriod + " years");
    }
}

public class Electronics {
    public static void main(String[] args) {
      
        ElectronicProduct phone = new ElectronicProduct("EP101", "Smartphone", 25000.00);
        phone.displayDetails();
        phone.applyDiscount(10);

        WashingMachine washer = new WashingMachine("WM202", "LG TurboWash", 38000.00, 2);
        washer.displayDetails();
        washer.applyDiscount(15);
        washer.extendWarranty(1);
        washer.displayDetails();
    }
}