package Model;

public class Course {
    private int courseId;
    private String courseName;
    private String courseDuration;
    private int courseFees;

    public Course(int courseId, String courseName, String courseDuration, int courseFees) {
        this.courseId = courseId;
        this.courseDuration=courseDuration;
        this.courseFees=courseFees;
        this.courseName=courseName;
    }

    public String getCourseDuration() {
        return courseDuration;
    }

    public int getCourseFees() {
        return courseFees;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }
}
