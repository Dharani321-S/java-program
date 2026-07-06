import java.util.Scanner;
class Shape {
    public String shapeName;
    public Shape(String shapeName) {
        this.shapeName = shapeName;
    }
public Double calculateArea() {
        return 0.0;
    }
public String getShapeName() {
        return shapeName;
    }
public void setShapeName(String shapeName) {
        this.shapeName = shapeName;
    }
}
class Square extends Shape {
    private Integer side;
    public Square(Integer side) {
        super("Square");
        this.side = side;
    }
    public Double calculateArea() {
        return (double) (side * side);
    }
    public Integer getSide() {
        return side;
    }
    public void setSide(Integer side) {
        this.side = side;
    }
}
class Rectangle extends Shape {
    private Integer length;
    private Integer breadth;
        public Rectangle(Integer length, Integer breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }
    public Double calculateArea() {
        return (double) (length * breadth);
    }
    public Integer getLength() {
        return length;
    }
    public void setLength(Integer length) {
        this.length = length;
    }
    public Integer getBreadth() {
        return breadth;
    }
    public void setBreadth(Integer breadth) {
        this.breadth = breadth;
    }
}
class Circle extends Shape {
    private Integer radius;
    public Circle(Integer radius) {
        super("Circle");
        this.radius = radius;
    }
    public Double calculateArea() {
        return Math.PI * radius * radius;
    }
    public Integer getRadius() {
        return radius;
    }
    public void setRadius(Integer radius) {
        this.radius = radius;
    }
}
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Rectangle");
        System.out.println("2. Square");
        System.out.println("3. Circle");
        System.out.println("Area Calculator --- Choose your shape");
        int choice = sc.nextInt();
        Shape shape = null;

        if (choice == 1) {
            System.out.println("Enter length and breadth:");
            int length = sc.nextInt();
            int breadth = sc.nextInt();
            shape = new Rectangle(length, breadth);
        } else if (choice == 2) {
            System.out.println("Enter side:");
            int side = sc.nextInt();
            shape = new Square(side);
        } else if (choice == 3) {
            System.out.println("Enter Radius:");
            int radius = sc.nextInt();
            shape = new Circle(radius);
        }

        if (shape != null) {
            System.out.printf("Area of %s is:%.2f%n", shape.getShapeName(), shape.calculateArea());
        }

        sc.close();
    }
}


