/**
 * The LeisureCentreTest class provides simple manual testing for the
 * leisure centre system in a teaching-style format.
 *
 * @author Sai Veerendra Patibandla
 */
public class LeisureCentreTest {
    /**
     * Manual tester for the leisure centre system.
     */
    public static void main(String[] args) {
        LeisureCentre centre = new LeisureCentre();
        centre.loadSampleData();

        System.out.println("*** TIMETABLE BY DAY ***");
        System.out.println(centre.viewTimetableByDay(DayOfWeekSlot.SUNDAY));

        System.out.println("*** TIMETABLE BY EXERCISE ***");
        System.out.println(centre.viewTimetableByExercise("Zumba"));

        System.out.println("*** TEST BOOKING ***");
        Booking booking = centre.bookLesson("M01", "L2S1");
        System.out.println(booking);

        System.out.println("*** TEST CHANGE BOOKING ***");
        Booking changedBooking = centre.changeBooking(booking.getBookingId(), "L2U1");
        System.out.println(changedBooking);

        System.out.println("*** TEST REVIEW ***");
        Review review = centre.addReview("M01", "L2U1", 5, "Excellent lesson");
        System.out.println(review);

        System.out.println("*** TEST REPORTS ***");
        ReportGenerator generator = new ReportGenerator(centre);
        System.out.println(generator.generateLessonReport());
        System.out.println(generator.generateHighestIncomeExerciseReport());
    }
}
