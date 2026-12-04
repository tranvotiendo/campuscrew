package dto;

/**
 *
 * @author tranvotiendo
 */
public class ReportDTO {

    private int reportID;
    private int clubID;
    private String clubName;
    private String clubType;
    private String color;
    private String term;
    private int activitiesDone;
    private int reportsApproved;
    private int trainingPoints;
    private String kpiStatus;

    public ReportDTO() {
    }

    public ReportDTO(int reportID, int clubID, String clubName, String clubType, String color, String term,
            int activitiesDone, int reportsApproved, int trainingPoints, String kpiStatus) {
        this.reportID = reportID;
        this.clubID = clubID;
        this.clubName = clubName;
        this.clubType = clubType;
        this.color = color;
        this.term = term;
        this.activitiesDone = activitiesDone;
        this.reportsApproved = reportsApproved;
        this.trainingPoints = trainingPoints;
        this.kpiStatus = kpiStatus;
    }

    public int getReportID() {
        return reportID;
    }

    public void setReportID(int reportID) {
        this.reportID = reportID;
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public int getActivitiesDone() {
        return activitiesDone;
    }

    public void setActivitiesDone(int activitiesDone) {
        this.activitiesDone = activitiesDone;
    }

    public int getReportsApproved() {
        return reportsApproved;
    }

    public void setReportsApproved(int reportsApproved) {
        this.reportsApproved = reportsApproved;
    }

    public int getTrainingPoints() {
        return trainingPoints;
    }

    public void setTrainingPoints(int trainingPoints) {
        this.trainingPoints = trainingPoints;
    }

    public String getKpiStatus() {
        return kpiStatus;
    }

    public void setKpiStatus(String kpiStatus) {
        this.kpiStatus = kpiStatus;
    }
}
