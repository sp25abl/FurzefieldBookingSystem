/**
 * The ExerciseType class stores the name of an exercise and its fixed price.
 * The same exercise keeps the same price for all lesson slots.
 *
 * @author Sai Veerendra Patibandla
 */
public class ExerciseType {
    private String name;
    private double price;

    public ExerciseType(String name, double price) {
        this.name = name;
        this.price = price;
    }

    /**
     * @return The name of this exercise type.
     */
    public String getName() {
        return name;
    }

    /**
     * @return The fixed price for this exercise type.
     */
    public double getPrice() {
        return price;
    }

    /**
     * @return A string containing the exercise name and price.
     */
    public String toString() {
        return name + " (£" + String.format("%.2f", price) + ")";
    }
}
