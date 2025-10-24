import java.util.Scanner;

public class Employee {

    private String name;
    private String jobTitle;
    private double salary;

 
    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }
    public String getName() {
        return name;
    }
   public String getJobTitle() {
        return jobTitle;
    }
   public double getSalary() {
        return salary;
    }

    public void increaseSalary(double percent) {
        if (percent > 0) {
            salary += salary * (percent / 100);
            System.out.println(" Salary increased by " + percent + "%.");
        } else {
            System.out.println(" Invalid percentage.");
        }
    }

    public void updateSalary(double newSalary) {
        if (newSalary > 0) {
            salary = newSalary;
            System.out.println(" Salary updated successfully.");
        } else {
            System.out.println(" Invalid salary amount.");
        }
    }

 
    public void displayInfo() {
        System.out.println("\n--- Employee Information ---");
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Salary: ₱" + salary);
    }

   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter employee name: ");
        String name = input.nextLine();

        System.out.print("Enter job title: ");
        String jobTitle = input.nextLine();

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        Employee emp = new Employee(name, jobTitle, salary);
  
        emp.displayInfo();
     
        while (true) {
            System.out.println("\n===== Employee Menu =====");
            System.out.println("1. Increase Salary");
            System.out.println("2. Update Salary");
            System.out.println("3. View Employee Info");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter percentage increase: ");
                    double percent = input.nextDouble();
                    emp.increaseSalary(percent);
                    break;

                case 2:
                    System.out.print("Enter new salary amount: ");
                    double newSalary = input.nextDouble();
                    emp.updateSalary(newSalary);
                    break;

                case 3:
                    emp.displayInfo();
                    break;

                case 4:
                    System.out.println(" Exiting program...");
                    input.close();
                    return;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}

