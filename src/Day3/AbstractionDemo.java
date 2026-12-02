package Day3;

abstract class Shape {
    abstract double area();
    void message() {
        System.out.println("Calculating area");
    }
}
class Circle extends Shape {
    double radius;
    Circle(double radius) { this.radius = radius; }
    @Override
    double area() { return 3.14 * radius * radius; }
}
public class AbstractionDemo {
    public static void main(String[] args) {
        Shape s = new Circle(5);
        s.message();
        System.out.println("Area: " + s.area());
    }
}
