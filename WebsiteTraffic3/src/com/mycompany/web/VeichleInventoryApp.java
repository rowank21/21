import java.util.Scanner;

// Main application class
public class VeichleInventoryApp {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Capture input from user
        System.out.print("Enter the vehicle make: ");
        String make = scanner.nextLine();
        
        System.out.print("Enter the vehicle model: ");
        String model = scanner.nextLine();
        
        System.out.print("Enter the year of manufacture: ");
        int year = scanner.nextInt();
        
        // Instantiate the Car class
        Car car = new Car(make, model, year);
        
        // Display vehicle information
        car.displayVehicleInfo();
        
        scanner.close();
    }
}