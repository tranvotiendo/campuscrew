package dto;

/**
 *
 * @author tranvotiendo
 */
public class RoomDTO {

    private int roomID;
    private String roomName;
    private String building;
    private int capacity;
    private String status;

    public RoomDTO() {
    }

    public RoomDTO(int roomID, String roomName, String building, int capacity, String status) {
        this.roomID = roomID;
        this.roomName = roomName;
        this.building = building;
        this.capacity = capacity;
        this.status = status;
    }

    public int getRoomID() {
        return roomID;
    }

    public void setRoomID(int roomID) {
        this.roomID = roomID;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
