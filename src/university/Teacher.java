package university;

public class Teacher {
    private String name;
    private String department;
    private int experienceYears;

    public Teacher() {
        this("Unknown", "General", 0);
    }

    public Teacher(String name, String department, int experienceYears) {
        setName(name);
        setDepartment(department);
        setExperienceYears(experienceYears);
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setDepartment(String department) {
        if (department != null && !department.isEmpty()) {
            this.department = department;
        }
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears >= 0 && experienceYears <= 70) {
            this.experienceYears = experienceYears;
        }
    }

    public boolean isSenior() {
        return experienceYears >= 5;
    }
}