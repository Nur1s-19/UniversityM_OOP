package university;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Alex", 19, 3.5);
        s2.increaseGPA(0.3);
        s2.setGPA(5.0);

        System.out.println(s2.getName() + " GPA: " + s2.getGPA() + ", scholarship: " + s2.hasScholarship());
        System.out.println("Total students: " + Student.getTotalStudents());

        Course course = new Course("OOP", 5, 29, true);
        System.out.println("Available before: " + course.isAvailable());
        course.enrollStudent();
        System.out.println("Enrolled after: " + course.getEnrolledStudents());

        Teacher teacher = new Teacher("Serik", "CS", 8);
        System.out.println(teacher.getName() + ", senior: " + teacher.isSenior());
    }
}