import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Events.java - Final Project for COM212
 *
 * This class provides the Events and details for what an event is (OBJECT)
 *
 */

public class Events implements Comparable<Events> {
    private LocalDateTime dateTime;
    private String description;

    public Events(LocalDate date, LocalTime time, String description) {
        this.dateTime = LocalDateTime.of(date, time);
        this.description = description;
    }

    /**
     * Checks if the event has passed or not
     * @return true or false depending on if the event has passed or not
     */
    public boolean hasPassed() {
        return dateTime.isBefore(LocalDateTime.now());
    }

    /**
     * Sorts the events based on the date and time
     * @param other the object to be compared.
     * @return negative int if the event is earlier than the other,
     * 0 if they are at the same time, and positive if the event is later than the other
     */
    public int compareTo(Events other) {
        return this.dateTime.compareTo(other.dateTime);
    }

    @Override
    public String toString() {
        return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) + " " + description;
    }

    // Helper method
    public static Events fromString(String data) {
        // Try & Catch on the main code. If error, just return null (if the string that is inputted cant be converted to an event object)
        try {
            String[] parts = data.split(" ", 3); // splits data into three parts
            LocalDateTime dt = LocalDateTime.parse(parts[0] + " " + parts[1], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")); // Puts string into date object
            return new Events(dt.toLocalDate(), dt.toLocalTime(), parts[2]); // Return new event object
        } catch (Exception e) {
            return null;
        }
    }
}
