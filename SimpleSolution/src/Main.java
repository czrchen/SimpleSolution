// Main.java
public class Main {
    public static void main(String[] args) {
        User user = new User("Alice");
        Bike bike = new Bike("CityBike", 10.0, true, true); // Hardcoded features
        user.rentBike(bike);
    }
}



