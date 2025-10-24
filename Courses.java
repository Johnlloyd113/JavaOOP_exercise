class Course {
    protected String courseName;
    protected String instructor;
    protected int credits;


    public Course(String courseName, String instructor, int credits) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
    }


    public void displayDetails() {
        System.out.println("\n=== Course Details ===");
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Credits: " + credits);
    }
}
 
class OnlineCourse extends Course {
    private String platform;
    private int duration; 

   
    public OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
        super(courseName, instructor, credits);
        this.platform = platform;
        this.duration = duration;
    }

 
    public boolean isEligibleForCertificate() {
        return duration >= 4; 
    }

    @Override
    public void displayDetails() {
        System.out.println("\n=== Online Course Details ===");
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Credits: " + credits);
        System.out.println("Platform: " + platform);
        System.out.println("Duration: " + duration + " weeks");
        System.out.println("Eligible for Certificate: " + (isEligibleForCertificate() ? "Yes" : "No"));
    }
}


public class Courses {
    public static void main(String[] args) {
 
        Course course1 = new Course("Object-Oriented Programming", "Prof. Dela Cruz", 3);
        course1.displayDetails();

        OnlineCourse onlineCourse = new OnlineCourse("Web Development", "Ms. Santos", 4, "Coursera", 6);
        onlineCourse.displayDetails();

        OnlineCourse shortCourse = new OnlineCourse("Digital Marketing", "Mr. Reyes", 2, "Udemy", 3);
        shortCourse.displayDetails();
    }
}
