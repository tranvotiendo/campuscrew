package dto;

/**
 *
 * @author tranvotiendo
 */
public class ParticipantDTO {

    private int participantID;
    private int activityID;
    private String activityTitle;
    private String studentCode;
    private String fullName;
    private int pointsAwarded;
    private boolean attended;

    public ParticipantDTO() {
    }

    public ParticipantDTO(int participantID, int activityID, String activityTitle, String studentCode, String fullName, int pointsAwarded, boolean attended) {
        this.participantID = participantID;
        this.activityID = activityID;
        this.activityTitle = activityTitle;
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.pointsAwarded = pointsAwarded;
        this.attended = attended;
    }

    public int getParticipantID() {
        return participantID;
    }

    public void setParticipantID(int participantID) {
        this.participantID = participantID;
    }

    public int getActivityID() {
        return activityID;
    }

    public void setActivityID(int activityID) {
        this.activityID = activityID;
    }

    public String getActivityTitle() {
        return activityTitle;
    }

    public void setActivityTitle(String activityTitle) {
        this.activityTitle = activityTitle;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getPointsAwarded() {
        return pointsAwarded;
    }

    public void setPointsAwarded(int pointsAwarded) {
        this.pointsAwarded = pointsAwarded;
    }

    public boolean isAttended() {
        return attended;
    }

    public void setAttended(boolean attended) {
        this.attended = attended;
    }
}
