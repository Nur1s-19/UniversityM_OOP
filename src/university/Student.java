package university;

public class Student {

    private String name;
    private int age;
    private double GPA;

    private static int totalStudents = 0;

    public Student() {
        this("Unknown", 18, 0.0);
    }

    public Student(String name, int age, double GPA) {
        setName(name);
        setAge(age);
        setGPA(GPA);

        totalStudents++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGPA() {
        return GPA;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        }
    }

    public void setGPA(double GPA) {
        if (GPA >= 0.0 && GPA <= 4.0) {
            this.GPA = GPA;
        }
    }

    public boolean hasScholarship() {
        return GPA >= 3.0;
    }

    public void increaseGPA(double amount) {
        if (amount > 0 && GPA + amount <= 4.0) {
            this.GPA += amount;
        }
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}