import java.time.LocalDateTime;
import java.util.*;

public class ConferenceRoomSystem {
    private Map<String, String> rooms = new HashMap<>();
    private List<Booking> bookings = new ArrayList<>();

    public void addRoom(String roomId, String roomName) {
        if (rooms.containsKey(roomId)) {
            throw new IllegalArgumentException("Room ID already exists.");
        }
        rooms.put(roomId, roomName);
        System.out.println("Room added: " + roomName + " (ID: " + roomId + ")");
    }

    public List<String> viewAvailableRooms(LocalDateTime start, LocalDateTime end) {
        Set<String> available = new HashSet<>(rooms.keySet());
        for (Booking booking : bookings) {
            if (!(booking.endTime.isBefore(start) || booking.startTime.isAfter(end))) {
                available.remove(booking.roomId);
            }
        }
        return new ArrayList<>(available);
    }

    public void bookRoom(String user, String roomId, LocalDateTime start, LocalDateTime end) {
        if (!rooms.containsKey(roomId)) {
            throw new IllegalArgumentException("Invalid room ID.");
        }
        if (start.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Cannot book a room in the past.");
        }
        Booking newBooking = new Booking(user, roomId, start, end);
        for (Booking booking : bookings) {
            if (newBooking.overlaps(booking)) {
                throw new IllegalArgumentException("Room already booked for the given time slot.");
            }
        }
        bookings.add(newBooking);
        System.out.println("Room booked: " + roomId + " by " + user);
    }

    public void cancelBooking(String user, String roomId, LocalDateTime start, LocalDateTime end) {
        Iterator<Booking> iterator = bookings.iterator();
        while (iterator.hasNext()) {
            Booking booking = iterator.next();
            if (booking.user.equals(user) && booking.roomId.equals(roomId) &&
                booking.startTime.equals(start) && booking.endTime.equals(end)) {
                iterator.remove();
                System.out.println("Booking cancelled for room " + roomId + " by " + user);
                return;
            }
        }
        throw new IllegalArgumentException("No matching booking found to cancel.");
    }

    public List<Booking> listUserBookings(String user) {
        List<Booking> userBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.user.equals(user)) {
                userBookings.add(booking);
            }
        }
        return userBookings;
    }
}