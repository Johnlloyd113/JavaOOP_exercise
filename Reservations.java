class Reservation {
    protected String reservationID;
    protected String customerName;
    protected String date;
    protected String status;

    public Reservation(String reservationID, String customerName, String date) {
        this.reservationID = reservationID;
        this.customerName = customerName;
        this.date = date;
        this.status = "Pending";
    }

    public void checkStatus() {
        System.out.println("Reservation Status: " + status);
    }

    public void modifyReservation(String newDate) {
        this.date = newDate;
        System.out.println("Reservation date updated to: " + date);
    }

    public void confirmReservation() {
        this.status = "Confirmed";
        System.out.println("Reservation confirmed!");
    }

    public void cancelReservation() {
        this.status = "Cancelled";
        System.out.println("Reservation cancelled.");
    }

    public void displayDetails() {
        System.out.println("\n=== Reservation Details ===");
        System.out.println("Reservation ID: " + reservationID);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
    }
}


class ResortReservation extends Reservation {
    private int roomNumber;

    public ResortReservation(String reservationID, String customerName, String date, int roomNumber) {
        super(reservationID, customerName, date);
        this.roomNumber = roomNumber;
    }

    public void modifyRoom(int newRoomNumber) {
        this.roomNumber = newRoomNumber;
        System.out.println("Room number updated to: " + roomNumber);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Room Number: " + roomNumber);
    }
}


class RailwayReservation extends Reservation {
    private String seatNumber;

    public RailwayReservation(String reservationID, String customerName, String date, String seatNumber) {
        super(reservationID, customerName, date);
        this.seatNumber = seatNumber;
    }

    public void modifySeat(String newSeatNumber) {
        this.seatNumber = newSeatNumber;
        System.out.println("Seat number updated to: " + seatNumber);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Seat Number: " + seatNumber);
    }
}

public class Reservations{
    public static void main(String[] args) {
        
        ResortReservation resort = new ResortReservation("RES1001", "Queen", "2025-11-10", 204);
        resort.displayDetails();
        resort.confirmReservation();
        resort.modifyRoom(305);
        resort.modifyReservation("2025-11-12");
        resort.displayDetails();

       
        RailwayReservation railway = new RailwayReservation("RAIL2025", "Lloyd", "2025-12-05", "B12");
        railway.displayDetails();
        railway.checkStatus();
        railway.confirmReservation();
        railway.modifySeat("C5");
        railway.cancelReservation();
        railway.displayDetails();
    }
}
