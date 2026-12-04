package dto;

/**
 *
 * @author tranvotiendo
 */
public class ActivityDTO {

    private int activityID;
    private String title;
    private String eventDate;
    private String dayPart;
    private String monthPart;
    private String timeRange;
    private String location;
    private int clubID;
    private String clubName;
    private Integer roomID;
    private String roomName;
    private String status;
    private String tone;
    private String evidenceLink;
    private int ctsvRating;
    private String ctsvFeedback;
    private String term;

    public ActivityDTO() {
    }

    public ActivityDTO(int activityID, String title, String eventDate, String dayPart, String monthPart,
            String timeRange, String location, int clubID, String clubName, Integer roomID, String roomName,
            String status, String tone, String evidenceLink, int ctsvRating, String ctsvFeedback, String term) {
        this.activityID = activityID;
        this.title = title;
        this.eventDate = eventDate;
        this.dayPart = dayPart;
        this.monthPart = monthPart;
        this.timeRange = timeRange;
        this.location = location;
        this.clubID = clubID;
        this.clubName = clubName;
        this.roomID = roomID;
        this.roomName = roomName;
        this.status = status;
        this.tone = tone;
        this.evidenceLink = evidenceLink;
        this.ctsvRating = ctsvRating;
        this.ctsvFeedback = ctsvFeedback;
        this.term = term;
    }

    public int getActivityID() {
        return activityID;
    }

    public void setActivityID(int activityID) {
        this.activityID = activityID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public String getDayPart() {
        return dayPart;
    }

    public void setDayPart(String dayPart) {
        this.dayPart = dayPart;
    }

    public String getMonthPart() {
        return monthPart;
    }

    public void setMonthPart(String monthPart) {
        this.monthPart = monthPart;
    }

    public String getTimeRange() {
        return timeRange;
    }

    public void setTimeRange(String timeRange) {
        this.timeRange = timeRange;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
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

    public Integer getRoomID() {
        return roomID;
    }

    public void setRoomID(Integer roomID) {
        this.roomID = roomID;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTone() {
        return tone;
    }

    public void setTone(String tone) {
        this.tone = tone;
    }

    public String getEvidenceLink() {
        return evidenceLink;
    }

    public void setEvidenceLink(String evidenceLink) {
        this.evidenceLink = evidenceLink;
    }

    public int getCtsvRating() {
        return ctsvRating;
    }

    public void setCtsvRating(int ctsvRating) {
        this.ctsvRating = ctsvRating;
    }

    public String getCtsvFeedback() {
        return ctsvFeedback;
    }

    public void setCtsvFeedback(String ctsvFeedback) {
        this.ctsvFeedback = ctsvFeedback;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }
}
