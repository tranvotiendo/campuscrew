package dto;

/**
 *
 * @author tranvotiendo
 */
public class ApprovalDTO {

    private int approvalID;
    private int clubID;
    private String clubName;
    private String clubCode;
    private String requestType;
    private String submittedAgo;
    private String status;

    public ApprovalDTO() {
    }

    public ApprovalDTO(int approvalID, int clubID, String clubName, String clubCode, String requestType, String submittedAgo, String status) {
        this.approvalID = approvalID;
        this.clubID = clubID;
        this.clubName = clubName;
        this.clubCode = clubCode;
        this.requestType = requestType;
        this.submittedAgo = submittedAgo;
        this.status = status;
    }

    public int getApprovalID() {
        return approvalID;
    }

    public void setApprovalID(int approvalID) {
        this.approvalID = approvalID;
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

    public String getClubCode() {
        return clubCode;
    }

    public void setClubCode(String clubCode) {
        this.clubCode = clubCode;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getSubmittedAgo() {
        return submittedAgo;
    }

    public void setSubmittedAgo(String submittedAgo) {
        this.submittedAgo = submittedAgo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
