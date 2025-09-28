// Abstract class implementing iVehicle interface
public abstract class Veichle implements iVeichle {
    // Variables to store vehicle details
    private String make;
    private String model;
    private int year;
    
    // Constructor
    public Veichle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    
    // Get methods for variables
    public String getMake() {
        return make;
    }
    
    public String getModel() {
        return model;
    }
    
    public int getYear() {
        return year;
    }
}