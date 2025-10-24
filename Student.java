import java.util.ArrayList;

public class Student {

    private String name;
    private String grade;
    private ArrayList<String> courses;

 
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    public void addCourse(String course) {
        courses.add(course);
        System.out.println(course + " has been added for " + name + ".");
    }

    public void removeCourse(String course) {
        if (courses.remove(course)) {
            System.out.println(course + " has been removed from " + name + "'s courses.");
        } else {
            System.out.println(course + " was not found in " + name + "'s courses.");
        }
    }

    public void displayInfo() {
        System.out.println("\n--- Student Information ---");
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + (courses.isEmpty() ? "No courses enrolled" : courses));
        System.out.println("---------------------------");
    }
    public static void main(String[] args) {
       
        Student student1 = new Student("John  Lloyd", "Second year");

        student1.addCourse("ICT");
        student1.addCourse("PROGRAMMING");
        student1.addCourse("Computer Studies");

        student1.displayInfo();
        student1.removeCourse("Science");
        student1.displayInfo();
    }
}
