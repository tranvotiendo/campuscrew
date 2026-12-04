package dto;

/**
 *
 * @author tranvotiendo
 */
public class ClubDTO {

    private int clubID;
    private String clubName;
    private String clubType;
    private int eventsCount;
    private int membersCount;
    private int score;
    private String color;
    private String status;

    public ClubDTO() {
    }

    public ClubDTO(int clubID, String clubName, String clubType, int eventsCount, int membersCount, int score, String color, String status) {
        this.clubID = clubID;
        this.clubName = clubName;
        this.clubType = clubType;
        this.eventsCount = eventsCount;
        this.membersCount = membersCount;
        this.score = score;
        this.color = color;
        this.status = status;
    }

    public int getClubID() {
        return clubID;
    }

    public void setClubID(int clubID) {
        this.clubID = clubID;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public String getClubType() {
        return clubType;
    }

    public void setClubType(String clubType) {
        this.clubType = clubType;
    }

    public int getEventsCount() {
        return eventsCount;
    }

    public void setEventsCount(int eventsCount) {
        this.eventsCount = eventsCount;
    }

    public int getMembersCount() {
        return membersCount;
    }

    public void setMembersCount(int membersCount) {
        this.membersCount = membersCount;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
