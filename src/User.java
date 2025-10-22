import java.util.ArrayList;
import java.util.List;

public class User extends Account {
    private List<WorkoutSession> workoutSessions = new ArrayList<>();
    private double bodyWeight;

    public User(String username, String password, double bodyWeight) {
        super(username, password, "User");
        this.bodyWeight = bodyWeight;
    }

    public List<WorkoutSession> getWorkoutSessions() {
        return workoutSessions;
    }

    public void addWorkoutSession(WorkoutSession session) {
        workoutSessions.add(session);
    }

    public double getBodyWeight() {
        return bodyWeight;
    }

    public void setBodyWeight(double bodyWeight) {
        this.bodyWeight = bodyWeight;
    }
}
