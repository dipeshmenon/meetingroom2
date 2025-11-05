import java.time.LocalDateTime;

public class Booking {
    String user;
    String roomId;
    LocalDateTime startTime;
    LocalDateTime endTime;

    public Booking(String user, String roomId, LocalDateTime startTime, LocalDateTime endTime) {
        this.user = user;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public boolean overlaps(Booking other) {
        return this.roomId.equals(other.roomId) &&
               !(this.endTime.isBefore(other.startTime) || this.startTime.isAfter(other.endTime));
    }

    @Override
    public String toString() {
        return "Booking{" +
                "user='" + user + '\'' +
                ", roomId='" + roomId + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                '}';
    }
}