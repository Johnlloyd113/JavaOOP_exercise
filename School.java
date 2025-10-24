import java.util.ArrayList;

public class School {
   
    private ArrayList<String> students;
    private ArrayList<String> teachers;
    private ArrayList<String> classes;

   
    public School() {
        students = new ArrayList<>();
        teachers = new ArrayList<>();
        classes = new ArrayList<>();
    }

    public void addStudent(String studentName) {
        students.add(studentName);
        System.out.println("Student added: " + studentName);
    }

   
    public void removeStudent(String studentName) {
        if (students.remove(studentName)) {
            System.out.println(" Student removed: " + studentName);
        } else {
            System.out.println(" Student not found: " + studentName);
        }
    }

    public void addTeacher(String teacherName) {
        teachers.add(teacherName);
        System.out.println(" Teacher added: " + teacherName);
    }

    
    public void removeTeacher(String teacherName) {
        if (teachers.remove(teacherName)) {
            System.out.println("Teacher removed: " + teacherName);
        } else {
            System.out.println(" Teacher not found: " + teacherName);
        }
    }

    
    public void createClass(String className) {
        classes.add(className);
        System.out.println("New class created: " + className);
    }


    public void displayInfo() {
        System.out.println("\n===== SCHOOL INFORMATION =====");

        System.out.println("\nStudents:");
        if (students.isEmpty()) {
            System.out.println("No students enrolled.");
        } else {
            for (String s : students) System.out.println("- " + s);
        }

        System.out.println("\nTeachers:");
        if (teachers.isEmpty()) {
            System.out.println("No teachers assigned.");
        } else {
            for (String t : teachers) System.out.println("- " + t);
        }

        System.out.println("\nClasses:");
        if (classes.isEmpty()) {
            System.out.println("No classes created.");
        } else {
            for (String c : classes) System.out.println("- " + c);
        }

        System.out.println("================================");
    }

  
    public static void main(String[] args) {
        School mySchool = new School();

      
        mySchool.addStudent("LLoyd");
        mySchool.addStudent("Queen");
        mySchool.addStudent("Maria");

       
        mySchool.addTeacher("Mr. Mercaral");
        mySchool.addTeacher("Mr. Diangca");

        mySchool.createClass("Mathematics");
        mySchool.createClass("Science");
        mySchool.createClass("Computer Studies");

        mySchool.displayInfo();

      
        mySchool.removeStudent("LLoyd");
        mySchool.removeTeacher("Mr. Mercaral");

        mySchool.displayInfo();
    }
}
