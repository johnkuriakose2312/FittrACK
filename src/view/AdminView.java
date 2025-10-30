package view;

import javax.swing.*;
import java.awt.*;

public class AdminView extends JPanel {
    private final DefaultListModel<String> userListModel;
    private final JList<String> userList;
    private final JButton refreshButton, viewStatsButton, logoutButton, addUserButton;
    private final JLabel statsLabel;


    private final JTextField newUsernameField, newWeightField;
    private final JPasswordField newPasswordField;
    private final JButton submitUserButton;

    public AdminView() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        userListModel = new DefaultListModel<>();
        userList = new JList<>(userListModel);
        refreshButton = new JButton("Refresh Users");
        viewStatsButton = new JButton("View User Stats");
        logoutButton = new JButton("Logout");
        addUserButton = new JButton("Add New User");
        statsLabel = new JLabel("Statistics will appear here", SwingConstants.CENTER);


        newUsernameField = new JTextField(15);
        newPasswordField = new JPasswordField(15);
        newWeightField = new JTextField(5);
        submitUserButton = new JButton("Create User");


        userList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        statsLabel.setBorder(BorderFactory.createTitledBorder("Workout Statistics"));


        JPanel topPanel = createTopPanel();
        JPanel centerPanel = createCenterPanel();
        JPanel addUserPanel = createAddUserPanel();


        add(topPanel, BorderLayout.NORTH);
        add(addUserPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
        add(statsLabel, BorderLayout.SOUTH);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(refreshButton);
        panel.add(viewStatsButton);
        panel.add(addUserButton);
        panel.add(logoutButton);
        return panel;
    }

    private JPanel createAddUserPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Add New User"));
        panel.setPreferredSize(new Dimension(250, 300));


        JPanel usernamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        usernamePanel.add(new JLabel("Username:"));
        usernamePanel.add(newUsernameField);

        JPanel passwordPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        passwordPanel.add(new JLabel("Password:"));
        passwordPanel.add(newPasswordField);

        JPanel weightPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        weightPanel.add(new JLabel("Weight (kg):"));
        weightPanel.add(newWeightField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(submitUserButton);


        panel.add(usernamePanel);
        panel.add(Box.createVerticalStrut(10)); // Add spacing
        panel.add(passwordPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(weightPanel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(buttonPanel);
        panel.add(Box.createVerticalGlue()); //

        return panel;
    }

    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Users"));
        panel.add(new JScrollPane(userList), BorderLayout.CENTER);
        return panel;
    }


    public DefaultListModel<String> getUserListModel() { return userListModel; }
    public JList<String> getUserList() { return userList; }
    public JButton getRefreshButton() { return refreshButton; }
    public JButton getViewStatsButton() { return viewStatsButton; }
    public JButton getLogoutButton() { return logoutButton; }
    public JButton getAddUserButton() { return addUserButton; }
    public JTextField getNewUsernameField() { return newUsernameField; }
    public JPasswordField getNewPasswordField() { return newPasswordField; }
    public JTextField getNewWeightField() { return newWeightField; }
    public JButton getSubmitUserButton() { return submitUserButton; }
    public JLabel getStatsLabel() { return statsLabel; }

    public void clearAddUserForm() {
        newUsernameField.setText("");
        newPasswordField.setText("");
        newWeightField.setText("");
    }

    public void updateStats(String statsText) {
        statsLabel.setText("<html>" + statsText + "</html>");
    }
}