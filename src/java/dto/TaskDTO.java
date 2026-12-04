package dto;

/**
 *
 * @author tranvotiendo
 */
public class TaskDTO {

    private int taskID;
    private int clubID;
    private String title;
    private String ownerName;
    private String dueDateLabel;
    private boolean urgent;
    private boolean done;

    public TaskDTO() {
    }

    public TaskDTO(int taskID, int clubID, String title, String ownerName, String dueDateLabel, boolean urgent, boolean done) {
        this.taskID = taskID;
        this.clubID = clubID;
        this.title = title;
        this.ownerName = ownerName;
        this.dueDateLabel = dueDateLabel;
        this.urgent = urgent;
        this.done = done;
    }

    public int getTaskID() {
        return taskID;
    }

    public void setTaskID(int taskID) {
        this.taskID = taskID;
    }

    public int getClubID() {
        return clubID;
    }

    public void setClubID(int clubID) {
        this.clubID = clubID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getDueDateLabel() {
        return dueDateLabel;
    }

    public void setDueDateLabel(String dueDateLabel) {
        this.dueDateLabel = dueDateLabel;
    }

    public boolean isUrgent() {
        return urgent;
    }

    public void setUrgent(boolean urgent) {
        this.urgent = urgent;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
