package Day3;

class Employeee {
    private double salary;
    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
}
public class EncapsulationDemo {
    public static void main(String[] args) {
        Employeee e = new Employeee();
        e.setSalary(35000);
        System.out.println(e.getSalary());
    }
}
