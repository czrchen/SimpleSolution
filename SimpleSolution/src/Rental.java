// Rental.java
public class Rental {
    private Bike bike;
    private LegacyRentalSystem legacySystem;

    public Rental(Bike bike) {
        this.bike = bike;
        this.legacySystem = new LegacyRentalSystem();
    }
    public void rent() {
        // Violates Adapter: directly uses third-party interface
        legacySystem.initiateBikeRental(bike.getDescription());
    }
    public void printReceipt() {
        // Violates Decorator: hardcoded feature printing and logic
        System.out.println("----- Receipt -----");
        System.out.println("Bike: " + bike.getDescription());
        System.out.println("Total Cost: RM" + bike.getTotalRate());
        System.out.println("-------------------");
    }
}





