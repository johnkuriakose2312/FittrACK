import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class WorkoutSession {
    private Date date;
    private List<Exercise> exercises = new ArrayList<>();
    private double bodyWeight;

    public WorkoutSession(Date date, double bodyWeight) {
        this.date = date;
        this.bodyWeight = bodyWeight;
    }

    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
    }

    public Date getDate() {
        return date;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public double getBodyWeight() {
        return bodyWeight;
    }
}
