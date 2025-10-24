import java.util.ArrayList;

public class Restaurant {
    
    private ArrayList<String> menuItems;
    private ArrayList<Double> prices;
    private ArrayList<Double> ratings;


    public Restaurant() {
        menuItems = new ArrayList<>();
        prices = new ArrayList<>();
        ratings = new ArrayList<>();
    }

    public void addItem(String item, double price, double rating) {
        menuItems.add(item);
        prices.add(price);
        ratings.add(rating);
        System.out.println(item + " added to the menu with price ₱" + price + " and rating " + rating + ".");
    }
 
    public void removeItem(String item) {
        int index = menuItems.indexOf(item);
        if (index != -1) {
            menuItems.remove(index);
            prices.remove(index);
            ratings.remove(index);
            System.out.println(item + " has been removed from the menu.");
        } else {
            System.out.println(item + " not found in the menu.");
        }
    }
 
    public double calculateAverageRating() {
        if (ratings.isEmpty()) return 0.0;
        double sum = 0;
        for (double r : ratings) {
            sum += r;
        }
        return sum / ratings.size();
    }
 
    public void displayMenu() {
        System.out.println("\n=== Restaurant Menu ===");
        if (menuItems.isEmpty()) {
            System.out.println("No items available.");
        } else {
            for (int i = 0; i < menuItems.size(); i++) {
                System.out.println(menuItems.get(i) + " - ₱" + prices.get(i) + " (Rating: " + ratings.get(i) + ")");
            }
        }
    }
 
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        
        restaurant.addItem("Adobo", 120.00, 4.8);
        restaurant.addItem("Sinigang", 150.00, 4.6);
        restaurant.addItem("Kare-Kare", 180.00, 4.9);
      
        restaurant.displayMenu();

        restaurant.removeItem("Sinigang");

        restaurant.displayMenu();

        System.out.printf("\nAverage Restaurant Rating: %.2f\n", restaurant.calculateAverageRating());
    }
}
