import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The Lesson class stores all details for one exercise lesson.
 * It also stores the bookings and reviews linked to that lesson.
 *
 * @author Sai Veerendra Patibandla
 */
public class Lesson {
    private String lessonId;
    private ExerciseType exerciseType;
    private int weekendNumber;
    private DayOfWeekSlot day;
    private TimeSlot timeSlot;
    private int capacity;
    private ArrayList<Booking> bookings;
    private ArrayList<Review> reviews;

    public Lesson(String lessonId, ExerciseType exerciseType, int weekendNumber,
                  DayOfWeekSlot day, TimeSlot timeSlot, int capacity) {
        if (lessonId == null || lessonId.isEmpty()) {
            throw new IllegalArgumentException("Lesson ID cannot be null or empty.");
        }
        if (exerciseType == null) {
            throw new IllegalArgumentException("Exercise type cannot be null.");
        }
        if (day == null) {
            throw new IllegalArgumentException("Day cannot be null.");
        }
        if (timeSlot == null) {
            throw new IllegalArgumentException("Time slot cannot be null.");
        }
        if (weekendNumber < 1) {
            throw new IllegalArgumentException("Weekend number must be at least 1.");
        }
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1.");
        }
        this.lessonId = lessonId;
        this.exerciseType = exerciseType;
        this.weekendNumber = weekendNumber;
        this.day = day;
        this.timeSlot = timeSlot;
        this.capacity = capacity;
        bookings = new ArrayList<Booking>();
        reviews = new ArrayList<Review>();
    }

    /**
     * @return The unique ID for this lesson.
     */
    public String getLessonId() {
        return lessonId;
    }

    /**
     * @return The exercise type for this lesson.
     */
    public ExerciseType getExerciseType() {
        return exerciseType;
    }

    /**
     * @return The weekend number for this lesson.
     */
    public int getWeekendNumber() {
        return weekendNumber;
    }

    /**
     * @return The day on which this lesson takes place.
     */
    public DayOfWeekSlot getDay() {
        return day;
    }

    /**
     * @return The time slot for this lesson.
     */
    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    /**
     * @return The maximum capacity of this lesson.
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * @return The number of active bookings for this lesson.
     */
    public int getBookedCount() {
        int count = 0;
        for (Booking booking : bookings) {
            if (booking.isActive()) {
                count++;
            }
        }
        return count;
    }

    /**
     * @return true if the lesson still has free spaces.
     */
    public boolean hasSpace() {
        return getBookedCount() < capacity;
    }

    /**
     * Add a booking to this lesson.
     * Package-private: only LeisureCentre should invoke this so capacity and
     * time-conflict guards cannot be bypassed.
     * @param booking The booking to add.
     */
    void addBooking(Booking booking) {
        bookings.add(booking);
    }

    /**
     * Remove a booking from this lesson.
     * Package-private: only LeisureCentre should invoke this.
     * @param booking The booking to remove.
     */
    void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    /**
     * Add a review to this lesson.
     * Package-private: only LeisureCentre should invoke this so the attendance
     * guard in addReview cannot be bypassed.
     * @param review The review to add.
     */
    void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * @return An unmodifiable view of the bookings for this lesson.
     */
    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }

    /**
     * @return An unmodifiable view of the reviews for this lesson.
     */
    public List<Review> getReviews() {
        return Collections.unmodifiableList(reviews);
    }

    /**
     * @return The average rating for this lesson.
     */
    public double getAverageRating() {
        if (reviews.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (Review review : reviews) {
            total = total + review.getRating();
        }
        return (double) total / reviews.size();
    }

    /**
     * @return The total income earned by this lesson.
     */
    public double getIncome() {
        return getBookedCount() * exerciseType.getPrice();
    }

    /**
     * @return A string containing lesson details.
     */
    public String toString() {
        return lessonId + " | Weekend " + weekendNumber + " | " + day + " | " + timeSlot
                + " | " + exerciseType.getName() + " | Price £"
                + String.format("%.2f", exerciseType.getPrice())
                + " | Spaces " + getBookedCount() + "/" + capacity;
    }
}
