package studentSystems.model;

public class Instructor {
    private String instructorId;
    private String fullName;
    private String specialization;

    public Instructor(String instructorId, String fullName, String specialization) {
        this.instructorId = instructorId;
        this.fullName = fullName;
        this.specialization = specialization;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(String instructorId) {
        this.instructorId = instructorId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
