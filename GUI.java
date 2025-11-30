import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * GUI.java - Final Project for COM212
 *
 * This class provides the GUI for all the profiles
 *
 * I had no idea how to use java GUI before this so I had to use a lot of resources
 * SOURCES USED:
 * - GeeksForGeeks Java Swing & GUI Tutorials & Collectors:
 *      - https://www.geeksforgeeks.org/java-swing-jpanel-with-examples/
 *      - https://www.geeksforgeeks.org/java-collectors/
 *      - https://www.geeksforgeeks.org/java-jframe/
 *      - https://www.geeksforgeeks.org/java-joptionpane/
 *      - https://www.geeksforgeeks.org/ random issues
 * - Oracle JavaDocs:
 *      - Random stuff in the project I couldn't figure out
 * - StackOverflow:
 *      - For troubleshooting, debugging issues, and any other random stuff
 * - YouTube:
 *      - https://www.youtube.com/watch?v=4BRUmU-ETRk helped with GUI stuff
 */

public class GUI {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel cards;
    private JLabel title;
    private MySocialProfile profile;

    // Constructor
    public GUI() {
        initUI();
    }

    // Sets up the main UI frame and card-based layout (MAIN SCREEN)
    private void initUI() {
        frame = new JFrame("Social Profile"); // Title (TOP OF PROGRAM)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500); // Size
        frame.setLocationRelativeTo(null);

        title = new JLabel("Welcome", SwingConstants.CENTER); // WELCOME TEXT (MAIN SCREEN)
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        cardLayout = new CardLayout(); // Card layout
        cards = new JPanel(cardLayout);
        frame.add(cards, BorderLayout.CENTER);

        // Add main menu and profile creation screen to card layout
        cards.add(createMainMenu(), "MAIN");
        cards.add(createProfileForm(), "NEW");

        frame.setVisible(true);
        showCard("MAIN"); // show main menu when user first opens the program
    }

    // Creates the main menu panel with three buttons
    private JPanel createMainMenu() { // Main menu
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(80, 80, 80, 80));

        JButton createBtn = new JButton("Create New Account"); // Button 1
        JButton loadBtn = new JButton("Load Existing Account"); // Button 2
        JButton exitBtn = new JButton("Exit"); // Button 3

        // Button actions (what it does on a click)
        createBtn.addActionListener(e -> showCard("NEW")); // Loads a new card (SWITCHES SCREENS)
        loadBtn.addActionListener(e -> loadProfile()); // Load the card to show all profiles the user can get into
        exitBtn.addActionListener(e -> System.exit(0)); // End the program

        // Add buttons with spacing (Spacing to make it look nicer)
        panel.add(centered(createBtn));
        panel.add(Box.createVerticalStrut(15));
        panel.add(centered(loadBtn));
        panel.add(Box.createVerticalStrut(15));
        panel.add(centered(exitBtn));

        return panel;
    }

    // Creates the form for a user to create a new profile
    private JPanel createProfileForm() { // New profile screen
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JTextField nameField = new JTextField(15);
        JTextField emailField = new JTextField(15);
        JTextField passwordField = new JTextField(15);
        JTextField classYearField = new JTextField(15);

        // Text fields
        panel.add(centered(new JLabel("Full Name:")));
        panel.add(centered(nameField));
        panel.add(centered(new JLabel("Email:")));
        panel.add(centered(emailField));
        panel.add(centered(new JLabel("Password:")));
        panel.add(centered(passwordField));
        panel.add(centered(new JLabel("Class Year:")));
        panel.add(centered(classYearField));

        JButton createBtn = new JButton("Create Account"); // Create new account button
        JButton backBtn = new JButton("Back"); // Back to main menu button

        createBtn.addActionListener(e -> { // ACTIONS (ON CLICK)
            profile = SocialProfileActions.createAccount(
                    nameField.getText(), emailField.getText(),
                    passwordField.getText(), classYearField.getText()
            );
            cards.add(createHomeScreen(), "HOME"); // Creating the home screen once the user has created a new profile
            title.setText("Hello, " + profile.getName()); // New title on screen (TOP)
            showCard("HOME");
        });

        // Return to main menu
        backBtn.addActionListener(e -> showCard("MAIN")); // BACK TO MAIN MENU BUTTON (ON CLICK)

        panel.add(centered(createBtn));
        panel.add(centered(backBtn));
        return panel;
    }

    // Creates the home screen with profile details and action buttons
    private JScrollPane createHomeScreen() {
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Show upcoming events
        content.add(centered(new JLabel("Upcoming Events:")));
        for (Events e : profile.getEventQueue().toArray()) {
            content.add(centered(new JLabel(e.toString())));
        }

        // Show 3 most recent posts
        content.add(centered(new JLabel("Recent Posts:")));
        List<String> posts = profile.getPosts();
        int start = Math.max(0, posts.size() - 3);
        for (int i = start; i < posts.size(); i++) {
            content.add(centered(new JLabel(posts.get(i))));
        }

        // Show friends
        content.add(centered(new JLabel("Friends:")));
        for (String f : profile.getFriends()) {
            content.add(centered(new JLabel(f)));
        }

        // Buttons for user actions
        JButton newPostBtn = new JButton("New Post");
        JButton addEventBtn = new JButton("Add Event");
        JButton addFriendBtn = new JButton("Add Friend");
        JButton removeFriendBtn = new JButton("Remove Friend");
        JButton logoutBtn = new JButton("Logout");

        // Button actions
        newPostBtn.addActionListener(e -> postWindow());
        addEventBtn.addActionListener(e -> {
            cards.add(createEventForm(), "EVENT");
            showCard("EVENT");
        });
        addFriendBtn.addActionListener(e -> friendWindow());
        removeFriendBtn.addActionListener(e -> removeFriendWindow());
        logoutBtn.addActionListener(e -> {
            SocialProfileActions.saveProfile(profile);
            showCard("MAIN");
        });

        // Add buttons to the screen
        content.add(centered(newPostBtn));
        content.add(centered(addEventBtn));
        content.add(centered(addFriendBtn));
        content.add(centered(removeFriendBtn));
        content.add(centered(logoutBtn));

        // Scroll pane for long profiles
        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        return scrollPane;
    }

    // Creates the event form for adding a new event
    private JPanel createEventForm() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JTextField dateField = new JTextField(10);
        JTextField timeField = new JTextField(5);
        JTextField descField = new JTextField(15);

        // Form fields
        panel.add(centered(new JLabel("Date (YYYY-MM-DD):")));
        panel.add(centered(dateField));
        panel.add(centered(new JLabel("Time (HH:mm):")));
        panel.add(centered(timeField));
        panel.add(centered(new JLabel("Description:")));
        panel.add(centered(descField));

        JButton addBtn = new JButton("Add Event");
        JButton backBtn = new JButton("Back");

        // Add event and update profile
        addBtn.addActionListener(e -> {
            try {
                LocalDate d = LocalDate.parse(dateField.getText().trim());
                LocalTime t = LocalTime.parse(timeField.getText().trim());
                Events ev = new Events(d, t, descField.getText().trim());
                if (ev.hasPassed()) throw new IllegalStateException("Past");
                profile.addEvent(ev);
                SocialProfileActions.saveProfile(profile);
                updateHome();
            } catch (Exception ex) { // Invalid event (gets error if anything is wrong)
                JOptionPane.showMessageDialog(frame, "Invalid or past event.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Return to home
        backBtn.addActionListener(e -> showCard("HOME"));

        panel.add(centered(addBtn));
        panel.add(centered(backBtn));
        return panel;
    }

    // Refreshes the home screen with updated data
    private void updateHome() {
        cards.remove(cards.getComponent(2)); // Remove old home screen
        cards.add(createHomeScreen(), "HOME"); // Add new one
        showCard("HOME");
    }

    // Loads an existing user profile
    private void loadProfile() {
        List<String> accounts = SocialProfileActions.getAccounts();
        if (accounts.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No profiles.");
            return;
        }

        // Dropdown to select existing profile (from accounts)
        String email = (String) JOptionPane.showInputDialog(
                frame, "Select account:", "Load", JOptionPane.PLAIN_MESSAGE,
                null, accounts.toArray(), accounts.get(0));

        if (email != null) {
            profile = SocialProfileActions.loadProfile(email);
            cards.add(createHomeScreen(), "HOME");
            title.setText("Hello, " + profile.getName());
            showCard("HOME");
        }
    }

    // Window to create a new post
    private void postWindow() {
        String text = JOptionPane.showInputDialog(frame, "New Post:");
        if (text != null && !text.isBlank()) {
            SocialProfileActions.addPost(profile, text);
            updateHome();
        }
    }

    // Window to add a new friend
    private void friendWindow() {
        List<String> all = SocialProfileActions.getAccounts();

        List<String> options = all.stream()
                .filter(a -> !profile.getFriends().contains(a))
                .filter(a -> !a.equals(profile.getEmailAddress()))
                .toList();

        if (options.isEmpty()) { // Added all the possible profiles
            JOptionPane.showMessageDialog(frame, "No users left to add.");
            return;
        }

        // Friends
        String selected = (String) JOptionPane.showInputDialog(
                frame, "Select user to add:", "Add Friend", JOptionPane.PLAIN_MESSAGE, null, options.toArray(), options.get(0));

        if (selected != null) {
            SocialProfileActions.addFriend(profile, selected); // adds the selected friend
            updateHome();
        }
    }

    // Window to remove an existing friend
    private void removeFriendWindow() {
        List<String> friends = profile.getFriends(); // Getting all the friends

        // If the user has no friends
        if (friends.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "You have no friends to remove."); // User Message
            return;
        }

        // all the possible friends to remove
        String selected = (String) JOptionPane.showInputDialog(
                frame, "Select friend to remove:", "Remove Friend", JOptionPane.PLAIN_MESSAGE, null, friends.toArray(), friends.get(0));

        if (selected != null) {
            SocialProfileActions.removeFriend(profile, selected); // Remove the friend the user selected
            updateHome();
        }
    }

    // Switches the visible card in the layout

    private void showCard(String name) {
        cardLayout.show(cards, name);

        // condition ? valueIfTrue : valueIfFalse;
        // https://stackoverflow.com/questions/10336899/what-is-a-question-mark-and-colon-operator-used-for
        title.setText((profile != null && name.equals("HOME")) ? "Hello, " + profile.getName() : "Welcome");
    }

    // Wraps a component in a center-aligned panel
    // https://stackoverflow.com/questions/13250043/text-like-jpanel-wrapping-in-java-swing
    private Component centered(Component c) {
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.add(c);
        return wrapper;
    }

    // Open the GUI main
    public static void main(String[] args) {
        // Run the program
        System.out.println("Program Starting...");
        SwingUtilities.invokeLater(GUI::new);
    }
}