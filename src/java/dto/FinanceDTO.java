package dto;

/**
 *
 * @author tranvotiendo
 */
public class FinanceDTO {

    private int financeID;
    private int clubID;
    private String clubName;
    private String title;
    private String category;
    private long amount;
    private String txType;
    private String txDate;
    private String status;

    public FinanceDTO() {
    }

    public FinanceDTO(int financeID, int clubID, String clubName, String title, String category, long amount, String txType, String txDate, String status) {
        this.financeID = financeID;
        this.clubID = clubID;
        this.clubName = clubName;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.txType = txType;
        this.txDate = txDate;
        this.status = status;
    }

    public int getFinanceID() {
        return financeID;
    }

    public void setFinanceID(int financeID) {
        this.financeID = financeID;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public String getTxType() {
        return txType;
    }

    public void setTxType(String txType) {
        this.txType = txType;
    }

    public String getTxDate() {
        return txDate;
    }

    public void setTxDate(String txDate) {
        this.txDate = txDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
