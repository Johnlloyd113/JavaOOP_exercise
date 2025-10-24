import java.time.LocalDate;
import java.time.Period;

public class Employee2 {

    private String name;
    private double salary;
    private LocalDate hireDate;

  
    public Employee2(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

   
    public int getYearsOfService() {
        LocalDate today = LocalDate.now();
        return Period.between(hireDate, today).getYears();
    }


    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: $" + salary);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Years of Service: " + getYearsOfService());
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
    
        Employee2 emp1 = new Employee2("Queen Queen Dologuin", 50000, LocalDate.of(2017, 5, 10));
        Employee2 emp2 = new Employee2("John LLoyd L. Tadena", 65000, LocalDate.of(2020, 11, 3));

        emp1.displayDetails();
        emp2.displayDetails();
    }
}
