import java.util.ArrayList;

public class Flightreservation {
    // Attributes
    private ArrayList<String> availableFlights;
    private ArrayList<String> availableHotels;
    private ArrayList<String> bookedReservations;

  
    public Flightreservation() {
        availableFlights = new ArrayList<>();
        availableHotels = new ArrayList<>();
        bookedReservations = new ArrayList<>();

   
        availableFlights.add("Flight 101 - Manila to Cebu");
        availableFlights.add("Flight 202 - Manila to Davao");
        availableFlights.add("Flight 303 - Cebu to Palawan");

        availableHotels.add("Hotel Sunshine - Cebu");
        availableHotels.add("Ocean View Resort - Palawan");
        availableHotels.add("City Stay Inn - Davao");
    }


    public void searchFlights() {
        System.out.println("\n Available Flights:");
        for (String flight : availableFlights) {
            System.out.println("- " + flight);
        }
    }

    
    public void searchHotels() {
        System.out.println("\n Available Hotels:");
        for (String hotel : availableHotels) {
            System.out.println("- " + hotel);
        }
    }

    
    public void bookReservation(String reservation) {
        bookedReservations.add(reservation);
        System.out.println("\n" + reservation + " has been booked successfully!");
    }

    
    public void cancelReservation(String reservation) {
        if (bookedReservations.remove(reservation)) {
            System.out.println("\n " + reservation + " has been cancelled.");
        } else {
            System.out.println("\nReservation not found: " + reservation);
        }
    }

    public void viewBookings() {
        System.out.println("\n Your Booked Reservations:");
        if (bookedReservations.isEmpty()) {
            System.out.println("No reservations yet.");
        } else {
            for (String booking : bookedReservations) {
                System.out.println("- " + booking);
            }
        }
    }

    public static void main(String[] args) {
        Flightreservation travelApp = new Flightreservation();

        travelApp.searchFlights();
        travelApp.searchHotels();
        travelApp.bookReservation("Flight 101 - Manila to Cebu");
        travelApp.bookReservation("Hotel Sunshine - Cebu");
        travelApp.viewBookings();
        travelApp.cancelReservation("Flight 101 - Manila to Cebu");
        travelApp.viewBookings();
    }
}
