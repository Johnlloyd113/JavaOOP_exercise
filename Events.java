import java.util.ArrayList;

class Event {
    protected String eventName;
    protected String date;    
    protected String location;

    public Event(String eventName, String date, String location) {
        this.eventName = eventName;
        this.date = date;
        this.location = location;
    }

  
    public void displayDetails() {
        System.out.println("\n=== Event Details ===");
        System.out.println("Event Name: " + eventName);
        System.out.println("Date: " + date);
        System.out.println("Location: " + location);
    }

    public boolean hasConflict(Event otherEvent) {
        return this.date.equals(otherEvent.date) && this.location.equalsIgnoreCase(otherEvent.location);
    }
}


class Seminar extends Event {
    private int numberOfSpeakers;

    public Seminar(String eventName, String date, String location, int numberOfSpeakers) {
        super(eventName, date, location);
        this.numberOfSpeakers = numberOfSpeakers;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n=== Seminar Details ===");
        System.out.println("Title: " + eventName);
        System.out.println("Date: " + date);
        System.out.println("Location: " + location);
        System.out.println("Number of Speakers: " + numberOfSpeakers);
    }
}

class MusicalPerformance extends Event {
    private ArrayList<String> performers;

    public MusicalPerformance(String eventName, String date, String location, ArrayList<String> performers) {
        super(eventName, date, location);
        this.performers = performers;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n=== Musical Performance Details ===");
        System.out.println("Concert Title: " + eventName);
        System.out.println("Date: " + date);
        System.out.println("Location: " + location);
        System.out.println("Performers: " + String.join(", ", performers));
    }
}


public class Events {
    public static void main(String[] args) {
       
        Seminar seminar = new Seminar("Tech Innovations 2025", "2025-11-10", "Manila Convention Center", 5);
        seminar.displayDetails();

        ArrayList<String> performers = new ArrayList<>();
        performers.add("Sarah Geronimo");
        performers.add("Bamboo");
        performers.add("Moira Dela Torre");

        MusicalPerformance concert = new MusicalPerformance("Sounds of the Future", "2025-11-10", "Manila Convention Center", performers);
        concert.displayDetails();

        
        System.out.println("\n=== Schedule Check ===");
        if (seminar.hasConflict(concert)) {
            System.out.println(" Conflict detected! Both events are on the same date and location.");
        } else {
            System.out.println(" No conflict in the schedule.");
        }
    }
}
