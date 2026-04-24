/**
 * The Review class stores a member review for a lesson.
 * Each review contains a numeric rating and a text comment.
 *
 * @author Sai Veerendra Patibandla
 */
public class Review {
    private Member member;
    private Lesson lesson;
    private int rating;
    private String comment;

    public Review(Member member, Lesson lesson, int rating, String comment) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (lesson == null) {
            throw new IllegalArgumentException("Lesson cannot be null.");
        }
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }
        this.member = member;
        this.lesson = lesson;
        this.rating = rating;
        this.comment = comment;
    }

    /**
     * @return The member who wrote this review.
     */
    public Member getMember() {
        return member;
    }

    /**
     * @return The lesson being reviewed.
     */
    public Lesson getLesson() {
        return lesson;
    }

    /**
     * @return The numeric rating for this review.
     */
    public int getRating() {
        return rating;
    }

    /**
     * @return The written comment for this review.
     */
    public String getComment() {
        return comment;
    }

    /**
     * @return A string containing the review details.
     */
    public String toString() {
        return member.getName() + " rated " + lesson.getLessonId() + " as " + rating + "/5: " + comment;
    }
}
