package Day3;

class Students {
    int rollNo;
    String name;
    void displayDetails() {
        System.out.println(rollNo + " - " + name);
    }
}
public class ClassObjectDemo {
    public static void main(String[] args) {
        Students s1 = new Students();
        s1.rollNo = 101;
        s1.name = "Asha";
        s1.displayDetails();
    }
}

