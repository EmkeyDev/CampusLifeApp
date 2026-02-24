import java.util.ArrayList;
import java.util.List;

class Course {
    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() { return name; }
    public String getInstructor() { return instructor; }
    public int getCredits() { return credits; }

    @Override
    public String toString() {
        return "Course{name='" + name + "', instructor='" + instructor + "', credits=" + credits + "}";
    }
}

class AssignmentTask {
    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;

    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public String getTitle() { return title; }
    public Course getCourse() { return course; }
    public int getEstimatedHours() { return estimatedHours; }
    public int getDaysUntilDue() { return daysUntilDue; }
    public boolean isCompleted() { return completed; }

    public void markCompleted() { this.completed = true; }

    public boolean isUrgent() { return daysUntilDue <= 2 && !completed; }

    @Override
    public String toString() {
        return "AssignmentTask{title='" + title + "', course='" + course.getName() +
                "', estHours=" + estimatedHours + ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}

class StudySession {
    private Course course;
    private int minutes;

    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    public Course getCourse() { return course; }
    public int getMinutes() { return minutes; }

    public double hours() { return minutes / 60.0; }

    @Override
    public String toString() {
        return "StudySession{course='" + course.getName() + "', minutes=" + minutes + "}";
    }
}

public class CampusLifeApp {
     static void main(String[] args) {
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course discrete = new Course("Discrete Math", "Prof. Smith", 3);
        Course eng = new Course("English", "Ms. Brown", 2);

        List<AssignmentTask> tasks = new ArrayList<>();
        tasks.add(new AssignmentTask("Lab 2", oop, 3, 1)); // Срочно
        tasks.add(new AssignmentTask("Homework 1", discrete, 2, 5));
        tasks.add(new AssignmentTask("Essay", eng, 4, 2)); // Срочно
        tasks.add(new AssignmentTask("Project Part 1", oop, 10, 10));

        List<StudySession> sessions = new ArrayList<>();
        sessions.add(new StudySession(oop, 90));
        sessions.add(new StudySession(discrete, 60));
        sessions.add(new StudySession(oop, 45));

        System.out.println("--- ALL COURSES ---");
        System.out.println(oop);
        System.out.println(discrete);
        System.out.println(eng);

        System.out.println("\n--- ASSIGNMENTS ---");
        int totalRemHours = 0;
        for (AssignmentTask t : tasks) {
            String urgentTag = t.isUrgent() ? " [!!! URGENT !!!]" : "";
            System.out.println(t.toString() + urgentTag);
            if (!t.isCompleted()) {
                totalRemHours += t.getEstimatedHours();
            }
        }

        System.out.println("\nTotal estimated hours remaining: " + totalRemHours);

        System.out.println("\n STUDY TIME PER COURSE ");
        double oopTime = 0, discreteTime = 0;
        for (StudySession s : sessions) {
            if (s.getCourse().getName().equals("OOP")) oopTime += s.hours();
            if (s.getCourse().getName().equals("Discrete Math")) discreteTime += s.hours();
        }
        System.out.println("OOP: " + oopTime + " hours");
        System.out.println("Discrete Math: " + discreteTime + " hours");

        System.out.println("\n UPDATING LAB 2 ");
        tasks.get(0).markCompleted();
        System.out.println("Updated: " + tasks.get(0));

        int newTotalHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) newTotalHours += t.getEstimatedHours();
        }
        System.out.println("New total estimated hours: " + newTotalHours);
    }
}
