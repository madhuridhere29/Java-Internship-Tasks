package Day3;
class Employees {
    String name;
    Employees(String name) { this.name = name; }
    void showName() {
        System.out.println("Name: " + name);
    }
}
class Developer extends Employees {
    String language;
    Developer(String name, String language) {
        super(name);
        this.language = language;
    }
    void showWork() {
        System.out.println("Developer uses " + language);
    }
}
public class InheritanceDemo {
    public static void main(String[] args) {
        Developer d = new Developer("Neha", "Java");
        d.showName();
        d.showWork();
    }
}
