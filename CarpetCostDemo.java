import java.util.Scanner;
import java.text.DecimalFormat;
/**
 * Write a description of class CarpetCostDemo here.
 *
 * @author Alexander Ley, aley@student.sdccd.edu
 * @version V1.0
 * @since 11/16/2025
 */


public class CarpetCostDemo {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // Variables for user input
        String roomName;
        double roomLength, roomWidth;
        double costPerSquareFoot;

        System.out.println("--- 🏠 Carpet Cost Calculator ---");
        
        // 1. Get user input for the first room (Master Room data)
        System.out.print("Enter room name : ");
        roomName = keyboard.nextLine(); // Reading String first
        
        System.out.print("Enter room length in feet : ");
        // Ensure to handle the case where nextDouble() leaves a newline character
        roomLength = keyboard.nextDouble();
        
        System.out.print("Enter room width in feet : ");
        roomWidth = keyboard.nextDouble();
        
        System.out.print("Enter carpet cost per sq ft : ");
        costPerSquareFoot = keyboard.nextDouble();
        
        // --- Required Test Case 1: Master Room ---
        System.out.println("\n--- Test Case 1: Master Room ---");
        
        // 1) Create a temporary RoomSize object
        RoomSize tempRoom = new RoomSize(roomName, roomLength, roomWidth);
        
        // 1) Create masterRoom CarpetCost object using the temp object
        // NOTE: The CarpetCost constructor uses a copy constructor for safe aggregation.
        CarpetCost masterRoom = new CarpetCost(tempRoom, costPerSquareFoot);
        
        // 2) Print masterRoom
        System.out.println("Printing masterRoom object:");
        System.out.println(masterRoom);
        
        // ----------------------------------------------------
        // 3) Clear the carriage return left by the last nextDouble()
        // This is necessary before calling nextLine() again.
        String dummy = keyboard.nextLine();
        // ----------------------------------------------------

        // 4. Get user input for the second room (Living Room data)
        System.out.print("\n\nEnter SECOND room name ): ");
        roomName = keyboard.nextLine(); 
        
        System.out.print("Enter SECOND room length in feet : ");
        roomLength = keyboard.nextDouble();
        
        System.out.print("Enter SECOND room width in feet : ");
        roomWidth = keyboard.nextDouble();
        
        System.out.print("Enter SECOND carpet cost per sq ft : ");
        costPerSquareFoot = keyboard.nextDouble();
        
        // --- Required Test Case 2: Living Room ---
        System.out.println("\n--- Test Case 2: Living Room ---");
        
        // 4) Create livingRoom object by calling the RoomSize constructor
        // directly inside the CarpetCost constructor (anonymous object creation).
        CarpetCost livingRoom = new CarpetCost(new RoomSize(roomName, roomLength, roomWidth), costPerSquareFoot);
        
        // 5) Print livingRoom
        System.out.println("Printing livingRoom object:");
        System.out.println(livingRoom);
        
        keyboard.close();
        System.out.println("\n--- Program finished ---");
    }
}