import java.text.DecimalFormat;
/**
 * Write a description of class CarpetCost here.
 *
 * @author Alexander Ley, aley@student.sdccd.edu
 * @version V1.0
 * @since 11/16/2025
 */
public class CarpetCost {
    // Fields
    // Aggregation: RoomSize is an object via 'safe' copy constructor
    private RoomSize size; 
    private double costPerSqFt;

    /**
     * Constructor
     * @param area The RoomSize object.
     * @param cost The cost per square foot.
     */
    public CarpetCost(RoomSize area, double cost) {
        // IMPORTANT: Use the RoomSize copy constructor for SAFE AGGREGATION
        size = new RoomSize(area); 
        costPerSqFt = cost;
    }
    
    /**
     * Calculates and returns the total cost of the carpet.
     * @return The total cost, rounded to 2 decimal places.
     */
    public double getCost() {
        // Calculate total cost (Area * CostPerSqFt)
        double totalCost = size.getArea() * costPerSqFt;
        
        // Round to 2 decimal places
        return Math.round(totalCost * 100.0) / 100.0;
    }

    /**
     * Returns a string representation of the CarpetCost object.
     * @return A string with all relevant carpet cost information.
     */
    public String toString() {
        // Use DecimalFormat for currency and rounding requirements
        DecimalFormat currencyFormat = new DecimalFormat("0.00");
        
        // Calculate values for the string
        double area = size.getArea();
        double totalCost = getCost(); // Already rounded
        
        // The display logic needs to use the RoomSize toString() (or its parts)
        // and format costPerSqFt and totalCost as currency.
        
        // The instructions hint: "to simply have size + remaining items cost and total cost"
        // And: "It is best to use the RoomSize toString() to display name, length, and width"
        String output = size.toString() + "\n"; // e.g., Master Room (8.3 x 10.5 ft)
        
        output += "\tArea: " + currencyFormat.format(area) + " sq ft\n";
        output += "\tCost per sq ft: $" + currencyFormat.format(costPerSqFt) + "\n";
        output += "\tTotal Cost: $" + currencyFormat.format(totalCost);
        
        return output;
    }
}