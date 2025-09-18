class TriangleArea{
    public int base;
    public int height;
    
    public TriangleArea(int base, int height){
        this.base = base;
        this.height = height;
    }

    public void printBaseAndHeight(){
        System.out.println("The base of the triangle is "+base);
        System.out.println("The height of the triangle is "+height);
    }

    public void CalculateArea(){
        int area = (base*height)/2;
        System.out.println("The area of a Triangle is: "+area);

    }

}


public class areTri {
    public static void main(String[] args) {
        TriangleArea a1 = new TriangleArea(5, 2);
        a1.printBaseAndHeight();
        a1.CalculateArea();
    }
}