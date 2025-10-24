import java.util.ArrayList;

class Loyalcostumer {
    private String name;
    private String email;
    private ArrayList<Double> purchases;

    public Loyalcostumer(String name, String email) {
        this.name = name;
        this.email = email;
        this.purchases = new ArrayList<>();
    }

   
    public void addPurchase(double amount) {
        purchases.add(amount);
    }

    
    public double getTotalExpenditure() {
        double total = 0;
        for (double p : purchases) {
            total += p;
        }
        return total;
    }

    public void showInfo() {
        System.out.println("\nCustomer Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Total Spent: ₱" + getTotalExpenditure());
    }
}


class Loyalcustomer extends Loyalcostumer {
    private double discountRate;

    public Loyalcustomer(String name, String email, double discountRate) {
        super(name, email);
        this.discountRate = discountRate;
    }

    
    public double getDiscountedTotal() {
        double total = getTotalExpenditure();
        double discount = total * (discountRate / 100);
        return total - discount;
    }

    @Override
    public void showInfo() {
        System.out.println("\nLoyal Customer Info:");
        super.showInfo();
        System.out.println("Discount Rate: " + discountRate + "%");
        System.out.println("Total After Discount: ₱" + getDiscountedTotal());
    }
}

public class Loyal{
    public static void main(String[] args) {
       
        Loyalcostumer customer1 = new Loyalcostumer("John Lloyd", "john@Gmail.com");
        customer1.addPurchase(500.0);
        customer1.addPurchase(1200.0);
        customer1.showInfo();

    
        Loyalcustomer customer2 = new Loyalcustomer("Queen", "Queen@Gmail.com", 15);
        customer2.addPurchase(1000.0);
        customer2.addPurchase(2500.0);
        customer2.showInfo();
    }
}