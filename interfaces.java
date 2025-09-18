interface Shape {
    void draw();

    double getArea();
}

class Circle implements Shape {
    public int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    public void draw() {
        System.out.println("Drawing a circle with :" + radius);
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape {
    public double length;
    public double breath;

    public Rectangle(double length, double breath) {
        this.length = length;
        this.breath = breath;
    }

    public void draw() {
        System.out.println("Drawing a Rectangle with length " + length + " and breadth " + breath);

    }

    public double getArea() {
        return length * breath;
    }
}

public class interfaces {

    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(4.0, 5.0);
        s1.draw();
        s2.draw();
        System.out.println("Area of Circle: " + s1.getArea());
        System.out.println("Area of Rectangle: " + s2.getArea());

    }
}