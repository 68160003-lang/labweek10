package week10;

public class Circle {
    double radius;

    // Constructor แบบไม่รับค่า (กำหนดค่าเริ่มต้นให้ radius = 1)
    public Circle() {
        this.radius = 1;
    }

    // Constructor แบบรับค่า radius
    public Circle(double radius) {
        this.radius = radius;
    }

    // เมธอดหาพื้นที่
    public double area() {
        return 3.1416 * radius * radius;
    }

    // เมธอดหาเส้นรอบวง
    public double circumference() {
        return 2 * 3.1416 * radius;
    }

    // เมธอดแสดงผล
    public void display() {
        System.out.println("Circle:");
        System.out.println("Radius: " + radius);
        System.out.printf("Area = %.2f\n", area());
        System.out.printf("Circumference = %.2f\n", circumference());
    }
}
