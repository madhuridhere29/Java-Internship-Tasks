package Day3;

class Student {
    int rollNo;
    String name;
    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
}
public class ConstructorDemo {
    public static void main(String[] args) {
        Student s = new Student(101, "Asha");
        System.out.println(s.rollNo + " " + s.name);
    }
}

