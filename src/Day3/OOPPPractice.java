package Day3;
class Studentt {
    private int rollNo;
    private String name;
    private String course;
    Studentt(int rollNo, String name, String course) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
    }
    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public void displayDetails() {
        System.out.println("Studentt: " + name
                + " | Roll No: " + rollNo
                + " | Course: " + course);
    }
}
class Employee {
    private int employeeId;
    private String name;
    private double salary;
    Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        setSalary(salary);
    }
    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
    }
    public double getSalary() { return salary; }
    public void displayDetails() {
        System.out.println("Employee: " + name
                + " | ID: " + employeeId
                + " | Salary: " + salary);
    }
}
public class OOPPPractice {
    public static void main(String[] args) {
        Studentt s = new Studentt(101, "Asha", "Java");
        Employee e = new Employee(1, "Ravi", 35000);
        s.displayDetails();
        e.displayDetails();
    }
}
