import java.io.*;
import java.util.*;


/**
 * SocialProfileActions.java - Final Project for COM212
 *
 * This class provides a bunch of Utility methods for accessing files, creating, loading, and saving MySocialProfiles Objects
 *
 */

public class SocialProfileActions {

    // File that all the data is stored in
    private static final String PROFILE_FILE = "Profiles";

    /**
     * Create a new profile and add it to the main profiles file
     */
    public static MySocialProfile createAccount(String fullName, String email, String password, String classYear) {
        MySocialProfile profile = new MySocialProfile(fullName, email, password, classYear);
        saveProfile(profile); // save immediately
        return profile;
    }

    /**
     * Load all account emails from the file.
     */
    public static List<String> getAccounts() {
        List<String> accounts = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.endsWith(":")) {
                    accounts.add(line.substring(0, line.length() - 1));
                }
            }
        } catch (IOException e) {
            // No file yet or error
        }
        return accounts;
    }

    /**
     * Load a full profile from the file by getting the email
     */
    public static MySocialProfile loadProfile(String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader(PROFILE_FILE))) { // Opens and reads the file
            String line;
            boolean theLine = false;
            ArrayPriorityQueue events = new ArrayPriorityQueue(50);
            List<String> posts = new ArrayList<>();
            List<String> friends = new ArrayList<>();
            String fullName = null, password = null, classYear = null;
            while ((line = reader.readLine()) != null) {
                if (line.equals(email + ":")) {
                    theLine = true;
                    continue;
                }
                if (theLine) { // Checking the correct user
                    if (line.startsWith("    FULL NAME: ")) { // Getting name
                        fullName = line.substring(15);
                    } else if (line.startsWith("    PASSWORD: ")) { // Getting password
                        password = line.substring(14);
                    } else if (line.startsWith("    CLASS YEAR: ")) { // Getting class year
                        classYear = line.substring(16);
                    } else if (line.startsWith("    EVENTS: ")) { // Getting all events
                        String rest = line.substring(12);
                        // Checks if event has passed or not, if not it adds it into the users profile.
                        // Splits events using .split
                        if (!rest.isBlank()) {
                            for (String e : rest.split(",")) {
                                Events event = Events.fromString(e);
                                if (event != null && !event.hasPassed()) {
                                    events.insert(event);
                                }
                            }
                        }

                    } else if (line.startsWith("    POSTS: ")) { // Getting posts
                        String rest = line.substring(11);
                        if (!rest.isBlank()) {
                            posts.addAll(Arrays.asList(rest.split(",")));
                        }
                    } else if (line.startsWith("    FRIENDS: ")) { // Getting friends
                        String rest = line.substring(13);
                        if (!rest.isBlank()) {
                            friends.addAll(Arrays.asList(rest.split(",")));
                        }
                        break; // end
                    }
                }
            }

            if (fullName != null) {
                return new MySocialProfile(fullName, email, password, classYear, events, posts, friends);
            }

        } catch (IOException ex) { // Handles the error if the file is not found or cant be read
            ex.printStackTrace(); // Prints out the error to the console, so I can see what the problem is
        }
        return null;
    }

    /**
     * Updates the users profile in the file (adding friend, removing friend, adding post, adding event)
     */
    public static void saveProfile(MySocialProfile profile) {
        List<String> lines = new ArrayList<>();
        boolean replacing = false;
        boolean profileFound = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(PROFILE_FILE))) { // getting the file
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.equals(profile.getEmailAddress() + ":")) { // Found users profile
                    profileFound = true;
                    replacing = true;
                    lines.add(profile.toString()); // add updated profile

                    // skip the rest of the old profile block
                    while ((line = reader.readLine()) != null && !line.startsWith("    FRIENDS: ")) {
                        // skip lines
                    }
                    continue; // skip the "FRIENDS" line too
                }
                if (!replacing) {
                    lines.add(line); // keep original lines
                } else if (line.trim().isEmpty()) {
                    replacing = false; // end skipping when we hit a blank line (new profile)
                }
            }

        } catch (IOException e) {
            // If the file doesn't exist. (New profile is being created below)
        }

        if (!profileFound) {
            if (!lines.isEmpty()) lines.add(""); // add spacing
            lines.add(profile.toString()); // add new profile to the end
        }

        // Now write the entire content back to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PROFILE_FILE))) {
            for (String l : lines) {
                writer.write(l);
                writer.newLine();
            }
        } catch (IOException e) { // Getting file error
            System.out.println("DEBUG: File error");
        }
    }


    /**
     * Adds a friend that the user selected
     * @param profile users profile object
     * @param friendEmail friends email the user wants to add
     */
    public static void addFriend(MySocialProfile profile, String friendEmail) {
        profile.addFriend(friendEmail); // adding friend
        saveProfile(profile); // adding data into the file of the new friend
    }

    /**
     * Adds a post to the users profile
     * @param profile users profile object
     * @param post post the user wants to add
     */
    public static void addPost(MySocialProfile profile, String post) {
        profile.addPost(post); // adding post to users profile
        saveProfile(profile); // adding data into the file of the new post
    }

    /**
     * Removes a friend that the user selected
     * @param profile users profile object
     * @param friendEmail friends email the user wants to remove
     */
    public static void removeFriend(MySocialProfile profile, String friendEmail) {
        profile.removeFriend(friendEmail.trim()); // removing friend from the users profile
        saveProfile(profile); // removing data from the file of the old friend
    }

}
