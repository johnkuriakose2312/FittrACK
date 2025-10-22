import java.util.ArrayList;
import java.util.List;

public class Trainer extends Account {
    private List<User> assignedUsers = new ArrayList<>();

    public Trainer(String username, String password) {
        super(username, password, "Trainer");
    }

    public List<User> getAssignedUsers() {
        return assignedUsers;
    }

    public void assignUser(User user) {
        assignedUsers.add(user);
    }
}
