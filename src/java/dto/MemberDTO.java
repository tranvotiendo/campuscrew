package dto;

/**
 *
 * @author tranvotiendo
 */
public class MemberDTO {

    private int memberID;
    private String studentCode;
    private String fullName;
    private String email;
    private int clubID;
    private String clubName;
    private String roleName;
    private String joinDate;
    private String joinTerm;
    private String status;

    public MemberDTO() {
    }

    public MemberDTO(int memberID, String studentCode, String fullName, String email, int clubID, String clubName,
            String roleName, String joinDate, String joinTerm, String status) {
        this.memberID = memberID;
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.email = email;
        this.clubID = clubID;
        this.clubName = clubName;
        this.roleName = roleName;
        this.joinDate = joinDate;
        this.joinTerm = joinTerm;
        this.status = status;
    }

    public int getMemberID() {
        return memberID;
    }

    public void setMemberID(int memberID) {
        this.memberID = memberID;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(String joinDate) {
        this.joinDate = joinDate;
    }

    public String getJoinTerm() {
        return joinTerm;
    }

    public void setJoinTerm(String joinTerm) {
        this.joinTerm = joinTerm;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
