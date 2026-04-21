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
        this.memberId = memberId;
        this.name = name;
        this.phone = phone;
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
