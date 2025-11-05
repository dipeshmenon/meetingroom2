import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        ConferenceRoomSystem system = new ConferenceRoomSystem();

        system.addRoom("R101", "Ocean View");
        system.addRoom("R102", "Mountain View");

        LocalDateTime start = LocalDateTime.now().plusHours(1);
        LocalDateTime end = start.plusHours(2);

        system.bookRoom("Dipesh", "R101", start, end);

        System.out.println("Available rooms: " + system.viewAvailableRooms(start, end));
        system.cancelBooking("Dipesh", "R101", start, end);

        System.out.println("Dipesh's bookings: " + system.listUserBookings("Dipesh"));
    }
}