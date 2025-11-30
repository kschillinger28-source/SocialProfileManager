import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * MySocialProfile.java - Final Project for COM212
 *
 * This class provides the main profile (USERS)
 * Includes all the details about a users and is the users (OBJECT)
 *
 */

public class MySocialProfile {
    private String fullName;
    private String emailAddress;
    private String password;
    private String classYear;
    private ArrayPriorityQueue upcomingEvents;
    private List<String> posts;
    private List<String> friends;

    // First Constructor
    public MySocialProfile(String fullName, String emailAddress, String password, String classYear, ArrayPriorityQueue upcomingEvents, List<String> posts, List<String> friends) {
        this.fullName = fullName; // Name
        this.emailAddress = emailAddress; // Email
        this.password = password; // Password
        this.classYear = classYear; // Class Year

        // Events Priority Queue
        this.upcomingEvents = Objects.requireNonNullElseGet(upcomingEvents, () -> new ArrayPriorityQueue(50));

        // Posts Array List
        this.posts = Objects.requireNonNullElseGet(posts, ArrayList::new);

        // Friends Array List
        this.friends = Objects.requireNonNullElseGet(friends, ArrayList::new);
    }

    // Second Constructor
    public MySocialProfile(String fullName, String emailAddress, String password, String classYear) {
        this.fullName = fullName;
        this.emailAddress = emailAddress;
        this.password = password;
        this.classYear = classYear;
        this.upcomingEvents = new ArrayPriorityQueue(50); // Events Priority Queue
        this.posts = new ArrayList<>();                   // Posts Array List
        this.friends = new ArrayList<>();                 // Friends Array List
    }

    /**
     * Gets users full name
     * @return users full name
     */
    public String getName() { return fullName; }

    /**
     * Gets users email address
     * @return users email
     */
    public String getEmailAddress() { return emailAddress; }

    /**
     * Gets the list of the users events
     * @return the users events in a ArrayPriorityQueue
     */
    public ArrayPriorityQueue getEventQueue() { return upcomingEvents; }

    /**
     * Gets the list of the users posts
     * @return the users posts in a list
     */
    public List<String> getPosts() { return posts; }

    /**
     * Gets the list of the users friends
     * @return the users friends in a list
     */
    public List<String> getFriends() { return friends; }

    /**
     * Adds event to the users profile
     * @param e the event to add
     */
    public void addEvent(Events e) { upcomingEvents.insert(e); }

    /**
     * Adds post to their profile
     * @param post the post to add
     */
    public void addPost(String post) { posts.add(post); }

    /**
     * Adds friends email on their profile
     * @param friendEmail the friends email to add
     */
    public void addFriend(String friendEmail) { friends.add(friendEmail); }

    /**
     * Removes friends email on their profile
     * @param friendEmail the friends email to remove
     */
    public void removeFriend(String friendEmail) { friends.remove(friendEmail); }

    /**
     * toString method
     * @return the string of a users profile
     */
    @Override // Overrides the original toString class
    public String toString() {
        return emailAddress + ":\n" +
                "    FULL NAME: " + fullName + "\n" +
                "    PASSWORD: " + password + "\n" +
                "    CLASS YEAR: " + classYear + "\n" +
                // .map is converting all the event objects into a string (enhanced for loop)
                // .collect and collectors.joining is putting all the strings from the events into one string
                // https://www.geeksforgeeks.org/arrays-in-java/
                // https://www.geeksforgeeks.org/arrays-stream-method-in-java/
                "    EVENTS: " + Arrays.stream(upcomingEvents.toArray()).map(Events::toString).collect(Collectors.joining(",")) + "\n" +
                "    POSTS: " + String.join(",", posts) + "\n" +
                "    FRIENDS: " + String.join(",", friends) + "\n";
    }
}
