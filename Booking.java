/**
 * The Booking class stores one member booking for one lesson.
 * It also stores the current booking status.
 *
 * @author Sai Veerendra Patibandla
 */
public class Booking {
    private String bookingId;
    private Member member;
    private Lesson lesson;
    private BookingStatus status;

    public Booking(String bookingId, Member member, Lesson lesson) {
        if (bookingId == null || bookingId.isEmpty()) {
            throw new IllegalArgumentException("Booking ID cannot be null or empty.");
        }
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (lesson == null) {
            throw new IllegalArgumentException("Lesson cannot be null.");
        }
        this.bookingId = bookingId;
        this.member = member;
        this.lesson = lesson;
        this.status = BookingStatus.BOOKED;
    }

    /**
     * @return The unique booking ID.
     */
    public String getBookingId() {
        return bookingId;
    }

    /**
     * @return The member who made this booking.
     */
    public Member getMember() {
        return member;
    }

    /**
     * @return The lesson linked to this booking.
     */
    public Lesson getLesson() {
        return lesson;
    }

    /**
     * @return The current booking status.
     */
    public BookingStatus getStatus() {
        return status;
    }

    /**
     * Change the lesson linked to this booking.
     * @param lesson The new lesson.
     */
    public void setLesson(Lesson lesson) {
        this.lesson = lesson;
    }

    /**
     * Update the booking status.
     * @param status The new status value.
     */
    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    /**
     * @return true if the booking has not been cancelled.
     */
    public boolean isActive() {
        return status != BookingStatus.CANCELLED;
    }

    /**
     * @return A string containing booking details.
     */
    public String toString() {
        return bookingId + " | " + member.getName() + " | " + lesson.getLessonId() + " | " + status;
    }
}
