
/**
 * Write a description of class Lab8 here.
 *
 * @author Alexander Ley, aley@student.sdccd.edu
 * @version V1.0
 * @since 11/16/2025
 */
public class RoomSize {
    // Fields
    private String name;
    private double length;
    private double width;

    /**
     * Constructor
     * @param inName The name of the room.
     * @param inLen The length of the room (feet).
     * @param inWidth The width of the room (feet).
     */
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy Constructor for safe aggregation.
     * @param object2 The RoomSize object to copy.
     */
    public RoomSize(RoomSize object2) {
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }

    /**
     * Calculates and returns the area of the room in square feet.
     * @return The area of the room.
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Returns a string representation of the RoomSize object.
     * @return A string showing the room's name, length, and width.
     */
    public String toString() {
        // Example: Master Room (12.0 x 15.0 ft)
        return name + " (" + length + " x " + width + " ft)";
    }
    
    // Getter method for use in CarpetCost's toString
    public String getName() {
        return name;
    }
    
    public double getLength() {
        return length;
    }
    
    public double getWidth() {
        return width;
    }
}