// Bike.java
public class Bike {
    private String model;
    private double hourlyRate;
    private boolean hasGPS;
    private boolean hasHelmet;
    public Bike(String model, double hourlyRate, boolean hasGPS, boolean hasHelmet) {
        this.model = model;
        this.hourlyRate = hourlyRate;
        this.hasGPS = hasGPS;
        this.hasHelmet = hasHelmet;
    }
    public String getDescription() {
        String desc = model;
        if (hasGPS) desc += " with GPS";
        if (hasHelmet) desc += " with Helmet";
        return desc;
    }
    public double getTotalRate() {
        double total = hourlyRate;
        if (hasGPS) total += 3.0;
        if (hasHelmet) total += 2.0;
        return total;
    }
}



