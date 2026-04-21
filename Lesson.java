import java.util.ArrayList;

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
     * @param booking The booking to add.
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    /**
     * Remove a booking from this lesson.
     * @param booking The booking to remove.
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    /**
     * Add a review to this lesson.
     * @param review The review to add.
     */
    public void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * @return All bookings stored for this lesson.
     */
    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    /**
     * @return All reviews stored for this lesson.
     */
    public ArrayList<Review> getReviews() {
        return reviews;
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
