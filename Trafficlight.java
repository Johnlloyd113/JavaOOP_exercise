import java.util.Scanner;

public class Trafficlight {
  
    private String color;
    private int duration; 

    public Trafficlight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

        public void changeColor(String newColor, int newDuration) {
        this.color = newColor;
        this.duration = newDuration;
        System.out.println("🚦 The traffic light changed to " + color + " for " + duration + " seconds.");
    }

    public boolean isRed() {
        return color.equalsIgnoreCase("red");
    }

    public boolean isGreen() {
        return color.equalsIgnoreCase("green");
    }
 
    public void displayStatus() {
        System.out.println("\n--- Traffic Light Status ---");
        System.out.println("Color: " + color);
        System.out.println("Duration: " + duration + " seconds");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

      
        System.out.print("Enter initial color of the traffic light: ");
        String color = input.nextLine();
        System.out.print("Enter duration (in seconds): ");
        int duration = input.nextInt();
        input.nextLine(); 
        Trafficlight light = new Trafficlight(color, duration);

        light.displayStatus();

        if (light.isRed()) {
            System.out.println(" Stop! The light is red.");
        } else if (light.isGreen()) {
            System.out.println(" Go! The light is green.");
        } else {
            System.out.println("Slow down! The light is yellow or another color.");
        }

        System.out.print("\nEnter new color: ");
        String newColor = input.nextLine();
        System.out.print("Enter new duration (in seconds): ");
        int newDuration = input.nextInt();

        light.changeColor(newColor, newDuration);
        light.displayStatus();

       
        if (light.isRed()) {
            System.out.println(" Stop! The light is red.");
        } else if (light.isGreen()) {
            System.out.println(" Go! The light is green.");
        } else {
            System.out.println("Slow down! The light is yellow or another color.");
        }

        input.close();
    }
}
