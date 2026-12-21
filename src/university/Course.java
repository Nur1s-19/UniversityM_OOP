package university;

public class Course {

    private String courseName;
    private int credits;
    private int enrolledStudents;
    private boolean isActive;

    public Course() {
        this("Unknown", 3, 0, true);
    }

    public Course(String courseName, int credits, int enrolledStudents, boolean isActive) {
        this.courseName = courseName;
        this.credits = credits;
        this.enrolledStudents = enrolledStudents;
        this.isActive = isActive;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public boolean getIsActive() {
        return isActive;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCredits(int credits) {
        if (credits > 0) {
            this.credits = credits;
        }
    }

    public void setEnrolledStudents(int enrolledStudents) {
        if (enrolledStudents >= 0) {
            this.enrolledStudents = enrolledStudents;
        }
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

    public boolean isAvailable() {
        return isActive && enrolledStudents < 30;
    }

    public void enrollStudent() {
        if (isAvailable()) {
            enrolledStudents++;
        }
    }
}
