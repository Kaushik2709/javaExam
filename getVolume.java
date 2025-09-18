class Square{

    public double side;

    public Square(double side) {
        this.side = side;
    }

    public double getVolume(){
        double volume = side * side * side;
        System.out.println("The volume of squre is "+volume);
        return volume;
    }

}

class Cylinder extends Square {

    public double height;

    public Cylinder(double radius, double height ){
        super(radius);
        this.height = height;
    }

    public double getVolume(){
        double volume = Math.PI * side * side * height;
          System.out.println("Volume of Cylinder: " + volume);
        return volume;
        
    }

}

public class getVolume {
    public static void main(String[] args) {
        Square cube = new Square(4);
        cube.getVolume();

        Cylinder cyl = new Cylinder(4, 5);
        cyl.getVolume();
    }
}
