import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class FitTrackApp extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    // Login components
    private JTextField usernameField = new JTextField(15);
    private JPasswordField passwordField = new JPasswordField(15);
    private JComboBox<String> roleCombo = new JComboBox<>(new String[]{"Admin", "Trainer", "User"});
    private JLabel loginMessage = new JLabel();

    // Data stores (simulate DB)
    private Map<String, Account> accounts = new HashMap<>();
    private User currentUser = null;
    private Trainer currentTrainer = null;

    // Admin dashboard
    private DefaultListModel<String> userListModel = new DefaultListModel<>();
    private JList<String> userList = new JList<>(userListModel);
    private DefaultListModel<String> trainerListModel = new DefaultListModel<>();
    private JList<String> trainerList = new JList<>(trainerListModel);

    // User dashboard
    private DefaultListModel<String> workoutListModel = new DefaultListModel<>();
    private JList<String> workoutList = new JList<>(workoutListModel);

    // Workout logging inputs
    private JTextField exerciseNameField = new JTextField(10);
    private JTextField weightField = new JTextField(5);
    private JTextField repsField = new JTextField(5);
    private JTextField userBodyWeightField = new JTextField(5);

    public FitTrackApp() {
        setTitle("FitTrack Gym Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        initData();

        // Setup login panel
        JPanel loginPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        gbc.gridx = 0; gbc.gridy = 0;
        loginPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        loginPanel.add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        loginPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        loginPanel.add(passwordField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        loginPanel.add(new JLabel("Role:"), gbc);
        gbc.gridx = 1;
        loginPanel.add(roleCombo, gbc);

        JButton loginBtn = new JButton("Login");
        gbc.gridx = 1; gbc.gridy = 3;
        loginPanel.add(loginBtn, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        loginMessage.setForeground(Color.RED);
        loginPanel.add(loginMessage, gbc);

        loginBtn.addActionListener(e -> handleLogin());

        // Dashboards added
        mainPanel.add(loginPanel, "Login");
        mainPanel.add(createAdminDashboard(), "Admin");
        mainPanel.add(createTrainerDashboard(), "Trainer");
        mainPanel.add(createUserDashboard(), "User");

        add(mainPanel);
        cardLayout.show(mainPanel, "Login");
    }

    private void initData() {
        accounts.put("admin", new Account("admin", "admin123", "Admin"));
        Trainer trainer = new Trainer("trainer1", "trainer123");
        accounts.put(trainer.getUsername(), trainer);
        User user = new User("user1", "user123", 75.0);
        accounts.put(user.getUsername(), user);
        trainer.assignUser(user);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleCombo.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            loginMessage.setText("Please enter username and password.");
            return;
        }

        Account acc = accounts.get(username);
        if (acc != null && acc.getPassword().equals(password) && acc.getRole().equals(role)) {
            loginMessage.setText("");
            resetLogin();

            switch (role) {
                case "Admin": cardLayout.show(mainPanel, "Admin"); refreshAdminLists(); break;
                case "Trainer":
                    currentTrainer = (Trainer) acc;
                    cardLayout.show(mainPanel, "Trainer");
                    refreshTrainerView();
                    break;
                case "User":
                    currentUser = (User) acc;
                    cardLayout.show(mainPanel, "User");
                    refreshUserWorkouts();
                    break;
            }
        } else {
            loginMessage.setText("Invalid credentials or role.");
        }
    }

    private void resetLogin() {
        usernameField.setText("");
        passwordField.setText("");
        roleCombo.setSelectedIndex(0);
    }

    private JPanel createAdminDashboard() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Admin Dashboard", SwingConstants.CENTER), BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);

        // Users panel
        JPanel usersPanel = new JPanel(new BorderLayout());
        usersPanel.add(new JLabel("Users"), BorderLayout.NORTH);
        usersPanel.add(new JScrollPane(userList), BorderLayout.CENTER);

        JPanel userControls = new JPanel();
        JTextField newUserField = new JTextField(10);
        JPasswordField newUserPass = new JPasswordField(10);
        JTextField newUserWeight = new JTextField(5);
        JButton addUserBtn = new JButton("Add User");
        JButton delUserBtn = new JButton("Delete User");
        userControls.add(new JLabel("Username:"));
        userControls.add(newUserField);
        userControls.add(new JLabel("Password:"));
        userControls.add(newUserPass);
        userControls.add(new JLabel("Weight (kg):"));
        userControls.add(newUserWeight);
        userControls.add(addUserBtn);
        userControls.add(delUserBtn);
        usersPanel.add(userControls, BorderLayout.SOUTH);

        // Trainers panel
        JPanel trainersPanel = new JPanel(new BorderLayout());
        trainersPanel.add(new JLabel("Trainers"), BorderLayout.NORTH);
        trainersPanel.add(new JScrollPane(trainerList), BorderLayout.CENTER);

        JPanel trainerControls = new JPanel();
        JTextField newTrainerField = new JTextField(10);
        JPasswordField newTrainerPass = new JPasswordField(10);
        JButton addTrainerBtn = new JButton("Add Trainer");
        JButton delTrainerBtn = new JButton("Delete Trainer");
        trainerControls.add(new JLabel("Username:"));
        trainerControls.add(newTrainerField);
        trainerControls.add(new JLabel("Password:"));
        trainerControls.add(newTrainerPass);
        trainerControls.add(addTrainerBtn);
        trainerControls.add(delTrainerBtn);
        trainersPanel.add(trainerControls, BorderLayout.SOUTH);

        splitPane.setLeftComponent(usersPanel);
        splitPane.setRightComponent(trainersPanel);
        splitPane.setDividerLocation(400);
        panel.add(splitPane, BorderLayout.CENTER);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            currentUser = null;
            currentTrainer = null;
            cardLayout.show(mainPanel, "Login");
        });
        panel.add(logoutBtn, BorderLayout.SOUTH);

        // Buttons actions
        addUserBtn.addActionListener(e -> {
            try {
                String uName = newUserField.getText().trim();
                String uPass = new String(newUserPass.getPassword());
                double weight = Double.parseDouble(newUserWeight.getText().trim());
                if (!uName.isEmpty() && !uPass.isEmpty() && weight > 0) {
                    if (accounts.containsKey(uName)) {
                        JOptionPane.showMessageDialog(this, "User exists.");
                    } else {
                        User user = new User(uName, uPass, weight);
                        accounts.put(uName, user);
                        refreshAdminLists();
                        newUserField.setText("");
                        newUserPass.setText("");
                        newUserWeight.setText("");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Enter valid data.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Weight must be a number.");
            }
        });

        delUserBtn.addActionListener(e -> {
            String selected = userList.getSelectedValue();
            if (selected != null) {
                accounts.remove(selected);
                refreshAdminLists();
            }
        });

        addTrainerBtn.addActionListener(e -> {
            String tName = newTrainerField.getText().trim();
            String tPass = new String(newTrainerPass.getPassword());
            if (!tName.isEmpty() && !tPass.isEmpty()) {
                if (accounts.containsKey(tName)) {
                    JOptionPane.showMessageDialog(this, "Trainer exists.");
                } else {
                    Trainer t = new Trainer(tName, tPass);
                    accounts.put(tName, t);
                    refreshAdminLists();
                    newTrainerField.setText("");
                    newTrainerPass.setText("");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Enter valid data.");
            }
        });

        delTrainerBtn.addActionListener(e -> {
            String selected = trainerList.getSelectedValue();
            if (selected != null) {
                accounts.remove(selected);
                refreshAdminLists();
            }
        });

        return panel;
    }

    private void refreshAdminLists() {
        userListModel.clear();
        trainerListModel.clear();
        for (Account acc : accounts.values()) {
            if (acc.getRole().equals("User")) userListModel.addElement(acc.getUsername());
            if (acc.getRole().equals("Trainer")) trainerListModel.addElement(acc.getUsername());
        }
    }

    private JPanel createTrainerDashboard() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Trainer Dashboard", SwingConstants.CENTER), BorderLayout.NORTH);

        JTextArea trainerArea = new JTextArea();
        trainerArea.setEditable(false);
        panel.add(new JScrollPane(trainerArea), BorderLayout.CENTER);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            currentTrainer = null;
            cardLayout.show(mainPanel, "Login");
        });
        panel.add(logoutBtn, BorderLayout.SOUTH);

        panel.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                if (currentTrainer != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Assigned Users:\n");
                    for (User u : currentTrainer.getAssignedUsers()) {
                        sb.append(u.getUsername())
                                .append(" - Body Weight: ").append(u.getBodyWeight()).append("kg\n");
                        sb.append("Workout Sessions: ").append(u.getWorkoutSessions().size()).append("\n\n");
                    }
                    trainerArea.setText(sb.toString());
                }
            }
        });

        return panel;
    }

    private JPanel createUserDashboard() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("User Dashboard", SwingConstants.CENTER), BorderLayout.NORTH);

        // Workout input panel
        JPanel logPanel = new JPanel();
        logPanel.add(new JLabel("Exercise Name:"));
        logPanel.add(exerciseNameField);
        logPanel.add(new JLabel("Weight (kg):"));
        logPanel.add(weightField);
        logPanel.add(new JLabel("Reps:"));
        logPanel.add(repsField);

        JButton addWorkoutBtn = new JButton("Add Workout");
        logPanel.add(addWorkoutBtn);
        panel.add(logPanel, BorderLayout.NORTH);

        // Workout history list and body weight update
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(new JLabel("Workout History:"), BorderLayout.NORTH);
        workoutList.setModel(workoutListModel);
        centerPanel.add(new JScrollPane(workoutList), BorderLayout.CENTER);

        JPanel weightPanel = new JPanel();
        weightPanel.add(new JLabel("Update Body Weight (kg):"));
        weightPanel.add(userBodyWeightField);
        JButton updateWeightBtn = new JButton("Update");
        weightPanel.add(updateWeightBtn);

        centerPanel.add(weightPanel, BorderLayout.SOUTH);
        panel.add(centerPanel, BorderLayout.CENTER);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            currentUser = null;
            cardLayout.show(mainPanel, "Login");
        });
        panel.add(logoutBtn, BorderLayout.SOUTH);

        addWorkoutBtn.addActionListener(e -> {
            if (currentUser != null) {
                try {
                    String exName = exerciseNameField.getText().trim();
                    double wt = Double.parseDouble(weightField.getText().trim());
                    int repCount = Integer.parseInt(repsField.getText().trim());

                    if (!exName.isEmpty() && wt > 0 && repCount > 0) {
                        WorkoutSession ws = new WorkoutSession(new Date(), currentUser.getBodyWeight());
                        ws.addExercise(new Exercise(exName, wt, repCount));
                        currentUser.addWorkoutSession(ws);
                        refreshUserWorkouts();
                        exerciseNameField.setText("");
                        weightField.setText("");
                        repsField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "Fill all fields with valid data.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Weight and reps must be numbers.");
                }
            }
        });

        updateWeightBtn.addActionListener(e -> {
            if (currentUser != null) {
                try {
                    double newWeight = Double.parseDouble(userBodyWeightField.getText().trim());
                    if (newWeight > 0) {
                        currentUser.setBodyWeight(newWeight);
                        JOptionPane.showMessageDialog(this, "Bodyweight updated.");
                        userBodyWeightField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "Enter a valid weight.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input.");
                }
            }
        });

        return panel;
    }

    private void refreshUserWorkouts() {
        workoutListModel.clear();
        if (currentUser != null) {
            for (WorkoutSession ws : currentUser.getWorkoutSessions()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Date: ").append(ws.getDate())
                        .append(", Bodyweight: ").append(ws.getBodyWeight()).append("kg, Exercises: ");
                for (Exercise ex : ws.getExercises()) {
                    sb.append(ex.getName())
                            .append(" (").append(ex.getWeight())
                            .append("kg x ").append(ex.getReps()).append("), ");
                }
                workoutListModel.addElement(sb.toString());
            }
        }
    }

    private void refreshTrainerView() {
        // Handled on component shown event
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FitTrackApp().setVisible(true);
        });
    }
}
