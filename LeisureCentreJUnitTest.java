import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit 4 tests for the Furzefield booking system.
 *
 * @author Sai Veerendra Patibandla
 */
public class LeisureCentreJUnitTest {
    private LeisureCentre centre;

    @Before
    public void setUp() {
        centre = new LeisureCentre();
        centre.loadSampleData();
    }

    // -----------------------------------------------------------------------
    // Booking tests
    // -----------------------------------------------------------------------

    @Test
    public void bookLessonCreatesBooking() {
        Booking booking = centre.bookLesson("M01", "L2S1");
        assertNotNull(booking);
        assertEquals("M01", booking.getMember().getMemberId());
        assertEquals("L2S1", booking.getLesson().getLessonId());
        assertTrue(booking.isActive());
    }

    @Test(expected = IllegalStateException.class)
    public void bookingFailsWhenTimeConflicts() {
        centre.bookLesson("M01", "L3S1");
        centre.bookLesson("M01", "L3S1");
    }

    @Test(expected = IllegalStateException.class)
    public void bookingFailsWhenLessonIsFull() {
        LeisureCentre freshCentre = new LeisureCentre();
        ExerciseType yoga = new ExerciseType("Yoga", 12.00);
        freshCentre.addExerciseType(yoga);
        freshCentre.addMember(new Member("T01", "Alice", "111"));
        freshCentre.addMember(new Member("T02", "Bob", "222"));
        freshCentre.addMember(new Member("T03", "Carol", "333"));
        freshCentre.addMember(new Member("T04", "Dave", "444"));
        freshCentre.addMember(new Member("T05", "Eve", "555"));
        freshCentre.addLesson(new Lesson("LT1", yoga, 1, DayOfWeekSlot.SATURDAY, TimeSlot.MORNING, 4));
        freshCentre.bookLesson("T01", "LT1");
        freshCentre.bookLesson("T02", "LT1");
        freshCentre.bookLesson("T03", "LT1");
        freshCentre.bookLesson("T04", "LT1");
        freshCentre.bookLesson("T05", "LT1");
    }

    // -----------------------------------------------------------------------
    // Change booking tests
    // -----------------------------------------------------------------------

    @Test
    public void changeBookingMovesBookingBetweenLessons() {
        Booking booking = centre.bookLesson("M05", "L7S1");
        Lesson oldLesson = centre.findLessonById("L7S1");
        Lesson newLesson = centre.findLessonById("L7U1");

        int oldCountBefore = oldLesson.getBookedCount();
        int newCountBefore = newLesson.getBookedCount();

        centre.changeBooking(booking.getBookingId(), "L7U1");

        assertEquals(newLesson, booking.getLesson());
        assertEquals(BookingStatus.CHANGED, booking.getStatus());
        assertEquals(oldCountBefore - 1, oldLesson.getBookedCount());
        assertEquals(newCountBefore + 1, newLesson.getBookedCount());
    }

    @Test(expected = IllegalStateException.class)
    public void changeBookingFailsWhenTargetIsTheSameLesson() {
        Booking booking = centre.bookLesson("M01", "L8U2");
        centre.changeBooking(booking.getBookingId(), "L8U2");
    }

    // -----------------------------------------------------------------------
    // Review tests
    // -----------------------------------------------------------------------

    @Test
    public void addReviewAcceptsValidRatingForBookedLesson() {
        Booking booking = centre.bookLesson("M03", "L5S2");
        Review review = centre.addReview("M03", booking.getLesson().getLessonId(), 5, "Excellent class");
        assertNotNull(review);
        assertEquals(5, review.getRating());
    }

    @Test(expected = IllegalArgumentException.class)
    public void addReviewRejectsRatingAboveFive() {
        centre.bookLesson("M04", "L5U1");
        centre.addReview("M04", "L5U1", 6, "Too high rating");
    }

    @Test(expected = IllegalArgumentException.class)
    public void addReviewRejectsRatingBelowOne() {
        centre.bookLesson("M06", "L8S2");
        centre.addReview("M06", "L8S2", 0, "Zero is not a valid rating");
    }

    @Test(expected = IllegalStateException.class)
    public void addReviewFailsWhenMemberDidNotAttendLesson() {
        centre.addReview("M01", "L8S1", 4, "Should not be allowed");
    }

    // -----------------------------------------------------------------------
    // Timetable tests
    // -----------------------------------------------------------------------

    @Test
    public void viewTimetableByDayReturnsSaturdayLessons() {
        String timetable = centre.viewTimetableByDay(DayOfWeekSlot.SATURDAY);
        assertTrue(timetable.contains("SATURDAY"));
        assertTrue(timetable.contains("L1S1"));
        assertFalse(timetable.contains("L1U1"));
    }

    @Test
    public void viewTimetableByExerciseReturnsOnlyMatchingLessons() {
        String timetable = centre.viewTimetableByExercise("Yoga");
        assertTrue(timetable.contains("Yoga"));
        assertFalse(timetable.contains("Zumba"));
    }

    // -----------------------------------------------------------------------
    // Report tests
    // -----------------------------------------------------------------------

    @Test
    public void reportsContainExpectedSections() {
        ReportGenerator generator = new ReportGenerator(centre);
        String lessonReport = generator.generateLessonReport();
        String incomeReport = generator.generateHighestIncomeExerciseReport();
        assertTrue(lessonReport.contains("Lesson attendance and average rating report"));
        assertTrue(incomeReport.contains("Highest income exercise:"));
    }

    // -----------------------------------------------------------------------
    // Direct value tests (module style: assertTrue + Double.compare)
    // Each test creates its own objects - no dependency on sample data.
    // Matches the style shown in the unit-test course examples.
    // -----------------------------------------------------------------------

    @Test
    public void exerciseTypePriceIsStoredCorrectly() {
        ExerciseType zumba = new ExerciseType("Zumba", 10.00);
        assertTrue(Double.compare(10.00, zumba.getPrice()) == 0);
    }

    @Test
    public void lessonBookedCountIsAccurate() {
        LeisureCentre c = new LeisureCentre();
        ExerciseType yoga = new ExerciseType("Yoga", 12.00);
        c.addExerciseType(yoga);
        c.addMember(new Member("A01", "Alice", "111"));
        c.addMember(new Member("A02", "Bob",   "222"));
        c.addLesson(new Lesson("LA1", yoga, 1, DayOfWeekSlot.SATURDAY, TimeSlot.MORNING, 4));
        c.bookLesson("A01", "LA1");
        c.bookLesson("A02", "LA1");
        Lesson lesson = c.findLessonById("LA1");
        assertTrue(lesson.getBookedCount() == 2);
    }

    @Test
    public void lessonHasSpaceWhenNotFull() {
        LeisureCentre c = new LeisureCentre();
        ExerciseType boxFit = new ExerciseType("Box Fit", 14.00);
        c.addExerciseType(boxFit);
        c.addMember(new Member("B01", "Carol", "333"));
        c.addLesson(new Lesson("LB1", boxFit, 1, DayOfWeekSlot.SUNDAY, TimeSlot.AFTERNOON, 4));
        c.bookLesson("B01", "LB1");
        Lesson lesson = c.findLessonById("LB1");
        assertTrue(lesson.hasSpace());
    }

    @Test
    public void lessonIncomeIsCorrect() {
        LeisureCentre c = new LeisureCentre();
        ExerciseType aquacise = new ExerciseType("Aquacise", 15.00);
        c.addExerciseType(aquacise);
        c.addMember(new Member("C01", "Dave",  "444"));
        c.addMember(new Member("C02", "Eve",   "555"));
        c.addMember(new Member("C03", "Farah", "666"));
        c.addLesson(new Lesson("LC1", aquacise, 1, DayOfWeekSlot.SATURDAY, TimeSlot.EVENING, 4));
        c.bookLesson("C01", "LC1");
        c.bookLesson("C02", "LC1");
        c.bookLesson("C03", "LC1");
        Lesson lesson = c.findLessonById("LC1");
        assertTrue(Double.compare(45.00, lesson.getIncome()) == 0);
    }

    @Test
    public void lessonAverageRatingIsCorrect() {
        LeisureCentre c = new LeisureCentre();
        ExerciseType bodyBlitz = new ExerciseType("Body Blitz", 13.00);
        c.addExerciseType(bodyBlitz);
        c.addMember(new Member("D01", "George", "777"));
        c.addMember(new Member("D02", "Hina",   "888"));
        c.addMember(new Member("D03", "Isaac",  "999"));
        c.addLesson(new Lesson("LD1", bodyBlitz, 1, DayOfWeekSlot.SUNDAY, TimeSlot.MORNING, 4));
        c.bookLesson("D01", "LD1");
        c.bookLesson("D02", "LD1");
        c.bookLesson("D03", "LD1");
        c.addReview("D01", "LD1", 2, "Not great");
        c.addReview("D02", "LD1", 4, "Good session");
        c.addReview("D03", "LD1", 3, "Average");
        Lesson lesson = c.findLessonById("LD1");
        assertTrue(Double.compare(3.0, lesson.getAverageRating()) == 0);
    }

    @Test
    public void reviewRatingIsStoredCorrectly() {
        Member member = new Member("E01", "Jade", "000");
        ExerciseType yoga = new ExerciseType("Yoga", 12.00);
        Lesson lesson = new Lesson("LE1", yoga, 1, DayOfWeekSlot.SATURDAY, TimeSlot.MORNING, 4);
        Review review = new Review(member, lesson, 4, "Satisfied");
        assertTrue(Double.compare(4, review.getRating()) == 0);
    }

    @Test
    public void memberIdIsStoredCorrectly() {
        Member member = new Member("M99", "Test User", "07000000099");
        assertTrue(member.getMemberId().equals("M99"));
    }
}
