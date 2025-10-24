import java.util.Scanner;
public class dog {
    private String name;
    private String breed;

    public dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getName() {
        return name;
    }

    public String getBreed() {
        return breed;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Breed: " + breed);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the name of the first dog: ");
        String name1 = input.nextLine();
        System.out.print("Enter the breed of the first dog: ");
        String breed1 = input.nextLine();

                dog dog1 = new dog(name1, breed1);

        System.out.print("\nEnter the name of the second dog: ");
        String name2 = input.nextLine();
        System.out.print("Enter the breed of the second dog: ");
        String breed2 = input.nextLine();

                dog dog2 = new dog(name2, breed2);
     
        System.out.println("\n--- Original Dog Info ---");
        dog1.displayInfo();
        dog2.displayInfo();

               System.out.println("Let's update the dog information.\n");

        System.out.print("Enter new name for first dog: ");
        dog1.setName(input.nextLine());
        System.out.print("Enter new breed for first dog: ");
        dog1.setBreed(input.nextLine());

        System.out.print("\nEnter new name for second dog: ");
        dog2.setName(input.nextLine());
        System.out.print("Enter new breed for second dog: ");
        dog2.setBreed(input.nextLine());

        System.out.println("\n--- Updated Dog Info ---");
        dog1.displayInfo();
        dog2.displayInfo();

        input.close();
    }
}