// User.java
public class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public void rentBike(Bike bike) {
        Rental rental = new Rental(bike);
        rental.rent();
        rental.printReceipt();
    }

    public String getName() {
        return name;
    }
}





