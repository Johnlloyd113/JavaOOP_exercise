class GymMembership {
    protected String memberName;
    protected String membershipType; 
    protected int duration; 

    public GymMembership(String memberName, String membershipType, int duration) {
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.duration = duration;
    }

    
    public double calculateFee() {
        double baseRate;

       
        switch (membershipType.toLowerCase()) {
            case "basic":
                baseRate = 500; 
                break;
            case "standard":
                baseRate = 800; 
                break;
            default:
                baseRate = 600; 
        }

        return baseRate * duration;
    }

    
    public void checkSpecialOffers() {
        if (duration >= 12) {
            System.out.println(" Special Offer: 1 month free for annual membership!");
        } else if (membershipType.equalsIgnoreCase("standard") && duration >= 6) {
            System.out.println(" Special Offer: Free gym bag for 6-month Standard members!");
        } else {
            System.out.println("No special offers available for this membership.");
        }
    }

    public void displayDetails() {
        System.out.println("\n=== Gym Membership Details ===");
        System.out.println("Member Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Total Fee: ₱" + calculateFee());
        checkSpecialOffers();
    }
}


class PremiumMembership extends GymMembership {
    private boolean personalTrainer;
    private boolean spaAccess;

    public PremiumMembership(String memberName, int duration, boolean personalTrainer, boolean spaAccess) {
        super(memberName, "Premium", duration);
        this.personalTrainer = personalTrainer;
        this.spaAccess = spaAccess;
    }

    @Override
    public double calculateFee() {
        double baseRate = 1200; 
        double total = baseRate * duration;

        if (personalTrainer) total += 300 * duration; 
        if (spaAccess) total += 200 * duration;       

        return total;
    }

    @Override
    public void checkSpecialOffers() {
        if (duration >= 6) {
            System.out.println("🌟 Premium Offer: Free massage session for 6-month+ members!");
        } else {
            System.out.println("No premium offers available.");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("\n=== Premium Membership Details ===");
        System.out.println("Member Name: " + memberName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Personal Trainer: " + (personalTrainer ? "Included" : "Not Included"));
        System.out.println("Spa Access: " + (spaAccess ? "Included" : "Not Included"));
        System.out.println("Total Fee: ₱" + calculateFee());
        checkSpecialOffers();
    }
}

public class Memberships {
    public static void main(String[] args) {
        
        GymMembership basic = new GymMembership("John Lloyd", "Standard", 6);
        basic.displayDetails();

        PremiumMembership premium = new PremiumMembership("Queen Dologuin", 8, true, true);
        premium.displayDetails();
    }
}


//ayaw ko bagsaka sir nyahahaahha