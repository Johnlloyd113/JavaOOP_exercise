import java.time.LocalTime;

public class Airplane {
   
    private String flightNumber;
    private String destination;
    private LocalTime departureTime;
    private boolean delayed;

   
    public Airplane(String flightNumber, String destination, LocalTime departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.delayed = false;
    }

 
    public void delayFlight(int minutes) {
        departureTime = departureTime.plusMinutes(minutes);
        delayed = true;
        System.out.println("✈️ Flight " + flightNumber + " is delayed by " + minutes + " minutes.");
    }

  
    public void checkStatus() {
        if (delayed) {
            System.out.println("Flight " + flightNumber + " is delayed. New departure time: " + departureTime);
        } else {
            System.out.println(" Flight " + flightNumber + " to " + destination + " is on time at " + departureTime);
        }
    }

    
    public void displayInfo() {
        System.out.println("\n--- Flight Information ---");
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + departureTime);
        System.out.println("Status: " + (delayed ? "Delayed" : "On Time"));
        System.out.println("---------------------------");
    }

    
    public static void main(String[] args) {
      
        Airplane flight1 = new Airplane("PR102", "Tokyo", LocalTime.of(10, 30));
        Airplane flight2 = new Airplane("CX901", "Hong Kong", LocalTime.of(14, 15));

     
        flight1.displayInfo();
        flight2.displayInfo();

     
        flight1.checkStatus();

   
        flight1.delayFlight(45);

     
        flight1.checkStatus();

       
        flight1.displayInfo();
    }
}
