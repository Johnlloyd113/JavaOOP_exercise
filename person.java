import java.util.Scanner;

public class person {
    // Attributes
    private String name;
    private int age;

    // Constructor
    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println();
    }

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

  
        System.out.print("Enter name for first person: ");
        String name1 = input.nextLine();
        System.out.print("Enter age for first person: ");
        int age1 = input.nextInt();
        input.nextLine(); 

        
        System.out.print("Enter name for second person: ");
        String name2 = input.nextLine();
        System.out.print("Enter age for second person: ");
        int age2 = input.nextInt();

    
        person person1 = new person(name1, age1);
        person person2 = new person(name2, age2);

     
        System.out.println("\n--- Person Information ---");
        person1.displayInfo();
        person2.displayInfo();

        input.close();
    }
}