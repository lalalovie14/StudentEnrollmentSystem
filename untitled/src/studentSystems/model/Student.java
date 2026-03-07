package studentSystems.model;

public class Student extends Person {
    private String program;

    public Student(String personID, String personName, String program) {
        super(personID, personName);
        this.program = program;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }
}
