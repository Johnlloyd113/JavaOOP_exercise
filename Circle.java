import java.util.Scanner;

public class Circle {
   
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double getRadius() {
        return radius;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();
 
        Circle circle = new Circle(radius);
    
        System.out.println("\n--- Circle Details ---");
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());
      
        System.out.print("\nEnter a new radius to modify the circle: ");
        double newRadius = input.nextDouble();
        circle.setRadius(newRadius);

        System.out.println("\n--- Updated Circle Details ---");
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());

        input.close();
    }
}