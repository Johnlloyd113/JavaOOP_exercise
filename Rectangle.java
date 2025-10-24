import java.util.Scanner;

public class Rectangle {
   
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    
    public double getArea() {
        return width * height;
    }

    
    public double getPerimeter() {
        return 2 * (width + height);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

      
        System.out.print("Enter the width of the rectangle: ");
        double width = input.nextDouble();

        System.out.print("Enter the height of the rectangle: ");
        double height = input.nextDouble();

        
        Rectangle rect = new Rectangle(width, height);

      
        System.out.println("\n--- Rectangle Details ---");
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Area: " + rect.getArea());
        System.out.println("Perimeter: " + rect.getPerimeter());

        input.close();
    }
}