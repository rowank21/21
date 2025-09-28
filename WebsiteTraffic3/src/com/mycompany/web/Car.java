// Subclass that extends Vehicle
public class Car extends Veichle {
    
    // Constructor
    public Car(String make, String model, int year) {
        super(make, model, year);
    }
    
    // Implementation of displayVehicleInfo method
    @Override
    public void displayVehicleInfo() {
        System.out.println("**********************************************");
        System.out.println("VEHICLE MAKE: " + getMake());
        System.out.println("VEHICLE MODEL: " + getModel());
        System.out.println("YEAR OF MANUFACTURE: " + getYear());
        System.out.println("**********************************************");
    }
}