package model;

public class User extends Account {
    private double bodyWeight;

    // Calls parent constructor and adds bodyWeight
    public User(String username, String password, double bodyWeight) {
        super(username, password, "User"); // Set role as "User" by default
        this.bodyWeight = bodyWeight;
    }

    public double getBodyWeight() { return bodyWeight; }
    public void setBodyWeight(double bodyWeight) {
        // Validation: weight must be positive
        if (bodyWeight > 0) {
            this.bodyWeight = bodyWeight;
        }
    }

    // Override toString for better object representation
    @Override
    public String toString() {
        return String.format("User: %s, Weight: %.1f kg", getUsername(), bodyWeight);
    }
}