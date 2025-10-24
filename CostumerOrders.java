
class CostumerOrder {
    protected String orderID;
    protected String customerName;
    protected String orderDate;

    public CostumerOrder(String orderID, String customerName, String orderDate) {
        this.orderID = orderID;
        this.customerName = customerName;
        this.orderDate = orderDate;
    }

    public void displayOrderDetails() {
        System.out.println("\n=== Customer Order Details ===");
        System.out.println("Order ID: " + orderID);
        System.out.println("Customer: " + customerName);
        System.out.println("Order Date: " + orderDate);
    }
}

class OnlineOrder extends CostumerOrder {
    private String deliveryAddress;
    private String trackingNumber;
    private String trackingStatus;

    public OnlineOrder(String orderID, String customerName, String orderDate, String deliveryAddress, String trackingNumber) {
        super(orderID, customerName, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
        this.trackingStatus = "Order Placed";
    }

    
    public int calculateDeliveryTime() {
        if (deliveryAddress.toLowerCase().contains("manila")) {
            return 2; 
        } else if (deliveryAddress.toLowerCase().contains("cebu")) {
            return 4; 
        } else if (deliveryAddress.toLowerCase().contains("davao")) {
            return 5;
        } else {
            return 7; 
        }
    }

    
    public void updateTrackingStatus(String newStatus) {
        trackingStatus = newStatus;
        System.out.println("Tracking status updated to: " + trackingStatus);
    }

    @Override
    public void displayOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Tracking Number: " + trackingNumber);
        System.out.println("Tracking Status: " + trackingStatus);
        System.out.println("Estimated Delivery Time: " + calculateDeliveryTime() + " days");
    }
}

public class CostumerOrders {
    public static void main(String[] args) {
       
        OnlineOrder order = new OnlineOrder(
            "ORD12345",
            "Lloyd",
            "2025-10-24",
            "Cebu City, Philippines",
            "TRK998877"
        );

      
        order.displayOrderDetails();

      
        System.out.println("\n=== Updating Tracking Status ===");
        order.updateTrackingStatus("Out for Delivery");
        order.updateTrackingStatus("Delivered Successfully");

       
        order.displayOrderDetails();
    }
}
