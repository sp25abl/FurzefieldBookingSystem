import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The LeisureCentre class manages members, lessons, bookings and reviews.
 * It contains the main booking and reporting logic for the system.
 *
 * @author Sai Veerendra Patibandla
 */
public class LeisureCentre {
    private ArrayList<Member> members;
    private ArrayList<ExerciseType> exerciseTypes;
    private ArrayList<Lesson> lessons;
    private ArrayList<Booking> bookings;
    private ArrayList<Review> reviews;
    private int bookingCounter;

    public LeisureCentre() {
        members = new ArrayList<Member>();
        exerciseTypes = new ArrayList<ExerciseType>();
        lessons = new ArrayList<Lesson>();
        bookings = new ArrayList<Booking>();
        reviews = new ArrayList<Review>();
        bookingCounter = 1;
    }

    /**
     * @return An unmodifiable view of all members in the system.
     */
    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }

    /**
     * @return An unmodifiable view of all exercise types in the system.
     */
    public List<ExerciseType> getExerciseTypes() {
        return Collections.unmodifiableList(exerciseTypes);
    }

    /**
     * @return An unmodifiable view of all lessons in the system.
     */
    public List<Lesson> getLessons() {
        return Collections.unmodifiableList(lessons);
    }

    /**
     * @return An unmodifiable view of all bookings in the system.
     */
    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }

    /**
     * @return An unmodifiable view of all reviews in the system.
     */
    public List<Review> getReviews() {
        return Collections.unmodifiableList(reviews);
    }

    /**
     * Add a member to the system.
     * @param member The member to add.
     */
    public void addMember(Member member) {
        members.add(member);
    }

    /**
     * Add an exercise type to the system.
     * @param exerciseType The exercise type to add.
     */
    public void addExerciseType(ExerciseType exerciseType) {
        exerciseTypes.add(exerciseType);
    }

    /**
     * Add a lesson to the system.
     * @param lesson The lesson to add.
     */
    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
    }

    /**
     * Find a member by ID.
     * @param memberId The member ID to search for.
     * @return The matching member, or null if not found.
     */
    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }
        return null;
    }

    /**
     * Find a lesson by ID.
     * @param lessonId The lesson ID to search for.
     * @return The matching lesson, or null if not found.
     */
    public Lesson findLessonById(String lessonId) {
        for (Lesson lesson : lessons) {
            if (lesson.getLessonId().equalsIgnoreCase(lessonId)) {
                return lesson;
            }
        }
        return null;
    }

    /**
     * Find a booking by ID.
     * @param bookingId The booking ID to search for.
     * @return The matching booking, or null if not found.
     */
    public Booking findBookingById(String bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equalsIgnoreCase(bookingId)) {
                return booking;
            }
        }
        return null;
    }

    /**
     * View all lessons for a given day.
     * @param day The day to filter by.
     * @return A formatted timetable string.
     */
    public String viewTimetableByDay(DayOfWeekSlot day) {
        String output = "Timetable for " + day + "\n";
        for (Lesson lesson : lessons) {
            if (lesson.getDay() == day) {
                output = output + lesson + "\n";
            }
        }
        return output;
    }

    /**
     * View all lessons for a given exercise type.
     * @param exerciseName The exercise name to filter by.
     * @return A formatted timetable string.
     */
    public String viewTimetableByExercise(String exerciseName) {
        String output = "Timetable for exercise: " + exerciseName + "\n";
        for (Lesson lesson : lessons) {
            if (lesson.getExerciseType().getName().equalsIgnoreCase(exerciseName)) {
                output = output + lesson + "\n";
            }
        }
        return output;
    }

    /**
     * Create a booking for a member on a lesson.
     * @param memberId The member making the booking.
     * @param lessonId The lesson to book.
     * @return The created booking.
     */
    public Booking bookLesson(String memberId, String lessonId) {
        Member member = findMemberById(memberId);
        Lesson lesson = findLessonById(lessonId);

        if (member == null) {
            throw new IllegalArgumentException("Member not found.");
        }
        if (lesson == null) {
            throw new IllegalArgumentException("Lesson not found.");
        }
        if (!lesson.hasSpace()) {
            throw new IllegalStateException("Lesson is full.");
        }
        if (hasTimeConflict(member, lesson)) {
            throw new IllegalStateException("Member already has a booking at that time.");
        }

        Booking booking = new Booking(createBookingId(), member, lesson);
        bookings.add(booking);
        lesson.addBooking(booking);
        return booking;
    }

    /**
     * Change an existing booking to a different lesson.
     * @param bookingId The booking to change.
     * @param newLessonId The replacement lesson ID.
     * @return The updated booking.
     */
    public Booking changeBooking(String bookingId, String newLessonId) {
        Booking booking = findBookingById(bookingId);
        Lesson newLesson = findLessonById(newLessonId);
        Lesson oldLesson;

        if (booking == null) {
            throw new IllegalArgumentException("Booking not found.");
        }
        if (newLesson == null) {
            throw new IllegalArgumentException("New lesson not found.");
        }
        if (!newLesson.hasSpace()) {
            throw new IllegalStateException("New lesson is full.");
        }
        if (booking.getLesson().getLessonId().equalsIgnoreCase(newLessonId)) {
            throw new IllegalStateException("Booking is already for this lesson.");
        }
        if (hasTimeConflictExcludingBooking(booking.getMember(), newLesson, booking)) {
            throw new IllegalStateException("Member already has another booking at that time.");
        }

        oldLesson = booking.getLesson();
        oldLesson.removeBooking(booking);
        booking.setLesson(newLesson);
        booking.setStatus(BookingStatus.CHANGED);
        newLesson.addBooking(booking);
        return booking;
    }

    /**
     * Add a review and rating for a lesson.
     * @param memberId The member leaving the review.
     * @param lessonId The lesson being reviewed.
     * @param rating The numeric rating from 1 to 5.
     * @param comment The written review comment.
     * @return The created review.
     */
    public Review addReview(String memberId, String lessonId, int rating, String comment) {
        Member member = findMemberById(memberId);
        Lesson lesson = findLessonById(lessonId);

        if (member == null) {
            throw new IllegalArgumentException("Member not found.");
        }
        if (lesson == null) {
            throw new IllegalArgumentException("Lesson not found.");
        }
        if (!memberAttendedLesson(member, lesson)) {
            throw new IllegalStateException("Review can only be added for a booked lesson.");
        }

        Review review = new Review(member, lesson, rating, comment);
        reviews.add(review);
        lesson.addReview(review);
        return review;
    }

    /**
     * Check whether a member already has a lesson in the same session.
     * @param member The member to check.
     * @param targetLesson The lesson to compare.
     * @return true if there is a time conflict.
     */
    public boolean hasTimeConflict(Member member, Lesson targetLesson) {
        for (Booking booking : bookings) {
            if (booking.isActive()
                    && booking.getMember().getMemberId().equalsIgnoreCase(member.getMemberId())
                    && isSameSession(booking.getLesson(), targetLesson)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check for a time conflict while ignoring one specific booking.
     * @param member The member to check.
     * @param targetLesson The lesson to compare.
     * @param bookingToIgnore The booking that should be ignored.
     * @return true if there is another conflicting booking.
     */
    public boolean hasTimeConflictExcludingBooking(Member member, Lesson targetLesson, Booking bookingToIgnore) {
        for (Booking booking : bookings) {
            if (booking != bookingToIgnore
                    && booking.isActive()
                    && booking.getMember().getMemberId().equalsIgnoreCase(member.getMemberId())
                    && isSameSession(booking.getLesson(), targetLesson)) {
                return true;
            }
        }
        return false;
    }

    //CHECKING WHETHER TWO LESSONS ARE IN THE SAME SESSION
    private boolean isSameSession(Lesson first, Lesson second) {
        return first.getWeekendNumber() == second.getWeekendNumber()
                && first.getDay() == second.getDay()
                && first.getTimeSlot() == second.getTimeSlot();
    }

    //CHECKING WHETHER A MEMBER ATTENDED A LESSON
    private boolean memberAttendedLesson(Member member, Lesson lesson) {
        for (Booking booking : bookings) {
            if (booking.isActive()
                    && booking.getMember().getMemberId().equalsIgnoreCase(member.getMemberId())
                    && booking.getLesson().getLessonId().equalsIgnoreCase(lesson.getLessonId())) {
                return true;
            }
        }
        return false;
    }

    //CREATING A NEW BOOKING ID
    private String createBookingId() {
        String bookingId = "B" + bookingCounter;
        bookingCounter++;
        return bookingId;
    }

    /**
     * Calculate total income for an exercise type across all lessons.
     * @param exerciseName The exercise name to total.
     * @return The total income value.
     */
    public double calculateIncomeForExercise(String exerciseName) {
        double total = 0.0;
        for (Lesson lesson : lessons) {
            if (lesson.getExerciseType().getName().equalsIgnoreCase(exerciseName)) {
                total = total + lesson.getIncome();
            }
        }
        return total;
    }

    /**
     * Load sample data to meet the coursework requirements.
     */
    public void loadSampleData() {
        ExerciseType yoga = new ExerciseType("Yoga", 12.00);
        ExerciseType zumba = new ExerciseType("Zumba", 10.00);
        ExerciseType aquacise = new ExerciseType("Aquacise", 15.00);
        ExerciseType boxFit = new ExerciseType("Box Fit", 14.00);
        ExerciseType bodyBlitz = new ExerciseType("Body Blitz", 13.00);

        addExerciseType(yoga);
        addExerciseType(zumba);
        addExerciseType(aquacise);
        addExerciseType(boxFit);
        addExerciseType(bodyBlitz);

        addMember(new Member("M01", "Asha Patel", "0700000001"));
        addMember(new Member("M02", "Ben Clarke", "0700000002"));
        addMember(new Member("M03", "Chloe Smith", "0700000003"));
        addMember(new Member("M04", "Daniel Reed", "0700000004"));
        addMember(new Member("M05", "Eva Khan", "0700000005"));
        addMember(new Member("M06", "Farah Ali", "0700000006"));
        addMember(new Member("M07", "George Hall", "0700000007"));
        addMember(new Member("M08", "Hina Shah", "0700000008"));
        addMember(new Member("M09", "Isaac King", "0700000009"));
        addMember(new Member("M10", "Jade Lewis", "0700000010"));

        ExerciseType[] rotation = {yoga, zumba, aquacise, boxFit, bodyBlitz, yoga};
        TimeSlot[] slots = {TimeSlot.MORNING, TimeSlot.AFTERNOON, TimeSlot.EVENING};

        int exerciseIndex = 0;
        for (int weekend = 1; weekend <= 8; weekend++) {
            for (int i = 0; i < slots.length; i++) {
                addLesson(new Lesson("L" + weekend + "S" + (i + 1), rotation[exerciseIndex % rotation.length],
                        weekend, DayOfWeekSlot.SATURDAY, slots[i], 4));
                exerciseIndex++;
            }
            for (int i = 0; i < slots.length; i++) {
                addLesson(new Lesson("L" + weekend + "U" + (i + 1), rotation[exerciseIndex % rotation.length],
                        weekend, DayOfWeekSlot.SUNDAY, slots[i], 4));
                exerciseIndex++;
            }
        }

        createSampleBookingsAndReviews();
    }

    //CREATING SAMPLE BOOKINGS, A BOOKING CHANGE AND REVIEWS
    private void createSampleBookingsAndReviews() {
        String[] memberIds = {"M01", "M02", "M03", "M04", "M05", "M06", "M07", "M08", "M09", "M10"};
        int reviewCount = 0;

        for (int i = 0; i < lessons.size(); i++) {
            Lesson lesson = lessons.get(i);
            String memberId = memberIds[i % memberIds.length];
            Booking booking = bookLesson(memberId, lesson.getLessonId());

            if (lesson.hasSpace() && i % 2 == 0) {
                bookLesson(memberIds[(i + 3) % memberIds.length], lesson.getLessonId());
            }

            if (reviewCount < 20) {
                int rating = (i % 5) + 1;
                addReview(memberId, lesson.getLessonId(), rating, "Enjoyable lesson number " + (i + 1));
                reviewCount++;
            }

            // Demonstrate a booking change exactly once, on the very first
            // seeded booking. This exercises the CHANGED status in the demo data.
            if (i == 0 && lessons.size() > 5) {
                changeBooking(booking.getBookingId(), lessons.get(5).getLessonId());
            }
        }
    }
}
