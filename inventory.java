import java.util.ArrayList;

class Product {
    private String name;
    private int quantity;
    public Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }
    public String getName() {
        return name;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return name + " - Quantity: " + quantity;
    }
}

public class inventory {
    private ArrayList<Product> products;

    public inventory() {
        products = new ArrayList<>();
    }

    
    public void addProduct(String name, int quantity) {
        products.add(new Product(name, quantity));
        System.out.println(" Added: " + name + " (Qty: " + quantity + ")");
    }

    public void removeProduct(String name) {
        boolean removed = products.removeIf(p -> p.getName().equalsIgnoreCase(name));
        if (removed) {
            System.out.println(" Removed: " + name);
        } else {
            System.out.println(" Product not found: " + name);
        }
    }


    public void checkLowInventory(int threshold) {
        System.out.println("\n--- Low Inventory Check (Below " + threshold + ") ---");
        boolean found = false;
        for (Product p : products) {
            if (p.getQuantity() < threshold) {
                System.out.println(" Low stock: " + p);
                found = true;
            }
        }
        if (!found) {
            System.out.println(" All products have sufficient stock.");
        }
        System.out.println("--------------------------------------");
    }

    public void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
        } else {
            for (Product p : products) {
                System.out.println(p);
            }
        }
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
        inventory storeInventory = new inventory();
        storeInventory.addProduct("Laptop", 10);
        storeInventory.addProduct("Mouse", 3);
        storeInventory.addProduct("Keyboard", 15);
        storeInventory.addProduct("USB Cable", 2);
        storeInventory.displayInventory();    
        storeInventory.checkLowInventory(5);
        storeInventory.removeProduct("Mouse");
        storeInventory.displayInventory();
    }
}
