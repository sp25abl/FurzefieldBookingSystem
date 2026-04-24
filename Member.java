/**
 * The Member class stores details about one leisure centre member.
 * A member can make lesson bookings and leave reviews.
 *
 * @author Sai Veerendra Patibandla
 */
public class Member {
    private String memberId;
    private String name;
    private String phone;

    public Member(String memberId, String name, String phone) {
        if (memberId == null || memberId.isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be null or empty.");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be null or empty.");
        }
        this.memberId = memberId;
        this.name = name;
        this.phone = phone;
    }

    /**
     * Two members are equal when their IDs match case-insensitively.
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Member)) return false;
        return memberId.equalsIgnoreCase(((Member) other).memberId);
    }

    @Override
    public int hashCode() {
        return memberId.toLowerCase().hashCode();
    }

    /**
     * @return The unique ID for this member.
     */
    public String getMemberId() {
        return memberId;
    }

    /**
     * @return The member's name.
     */
    public String getName() {
        return name;
    }

    /**
     * @return The member's phone number.
     */
    public String getPhone() {
        return phone;
    }

    /**
     * @return A string containing this member's details.
     */
    public String toString() {
        return memberId + " - " + name + " (" + phone + ")";
    }
}
