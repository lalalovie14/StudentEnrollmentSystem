package employee;

public class Employee {
    int employeeID;
    String employeeName;
    String Position;

    public Employee(){
        System.out.println("Hello");
    }

    public Employee(int id){
        System.out.println(id);
        employeeID = id;
    }

    public Employee(int id, String Name){
        employeeID = id;
        employeeName = Name;
    }
}
