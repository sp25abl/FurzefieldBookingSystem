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
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Exercise name cannot be null or empty.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Exercise price cannot be negative.");
        }
        this.name = name;
        this.price = price;
    }

    /**
     * Two exercise types are equal when their names match case-insensitively.
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ExerciseType)) return false;
        return name.equalsIgnoreCase(((ExerciseType) other).name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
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
