import java.util.Scanner;

class Shape{
    public void area(){
        System.out.println("The area of Shapes are ");
    }
}

class Circle extends Shape{
    int radius;
    public Circle(int radius){
        this.radius=radius;
    }
    @Override
    public void area(){
        System.out.println("Area of a Circle is: "+Math.PI * radius *radius);
    }
}

class Rectangle extends Shape{
    int side;
    public Rectangle(int side){
        this.side = side;
    }
    @Override
    public void area(){
        System.out.println("The area of a Rectangle is: "+ side*side);
    }
}


public class Polymorphism {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius");
        int radius = sc.nextInt();
        System.out.println("Enter the side of a Rectangle");
        int side = sc.nextInt();
        Shape s1 = new Circle(radius);
        Shape s2 = new Rectangle(side);

        s1.area();
        s2.area();
    }   
}