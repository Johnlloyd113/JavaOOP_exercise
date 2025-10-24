class Pet {
    protected String name;
    protected String species;
    protected int age;

    public Pet(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    
    public double calculateHumanAge() {
        return age * 5; 
    }

    public void displayDetails() {
        System.out.println("\n=== Pet Details ===");
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " years");
        System.out.println("Human Equivalent Age: " + calculateHumanAge() + " years");
    }
}


class Dog extends Pet {
    private String favoriteToy;

    public Dog(String name, int age, String favoriteToy) {
        super(name, "Dog", age);
        this.favoriteToy = favoriteToy;
    }

    @Override
    public double calculateHumanAge() {
        return age * 7; 
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Favorite Toy: " + favoriteToy);
    }
}


class Bird extends Pet {
    private double wingspan; 

    public Bird(String name, int age, double wingspan) {
        super(name, "Bird", age);
        this.wingspan = wingspan;
    }

    @Override
    public double calculateHumanAge() {
        return age * 4.5; 
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Wingspan: " + wingspan + " cm");
    }
}

public class Pets {
    public static void main(String[] args) {
     
        Dog dog = new Dog("choy", 3, "Rubber Bone");
        dog.displayDetails();

        
        Bird bird = new Bird("chay", 2, 35.5);
        bird.displayDetails();
    }
}