import java.util.Scanner;

class Shapes {
    double dimension1, dimension2;

    Shapes(double d1) {
        this.dimension1 = d1;
    }
    Shapes(double d1, double d2) {
        this.dimension1 = d1;
        this.dimension2 = d2;
    }

    double area(double side) {
        System.out.println("Area of Square:");
        return side * side;
    }
    double area(double length, double breadth) {
        System.out.println("Area of Rectangle:");
        return length * breadth;
    }
    double area(double base, double height, String shape) {
        System.out.println("Area of Triangle:");
        return 0.5 * base * height;
    }
    double areaCircle(double radius) {
        System.out.println("Area of Circle:");
        return Math.PI * radius * radius;
    }
}

public class ShapesMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Shapes s;

        System.out.print("Enter side of Square: ");
        double side = sc.nextDouble();
        s = new Shapes(side);
        System.out.println(s.area(side) + " sq units\n");

        System.out.print("Enter length of Rectangle: ");
        double length = sc.nextDouble();
        System.out.print("Enter breadth of Rectangle: ");
        double breadth = sc.nextDouble();
        s = new Shapes(length, breadth);
        System.out.println(s.area(length, breadth) + " sq units\n");

        System.out.print("Enter base of Triangle: ");
        double base = sc.nextDouble();
        System.out.print("Enter height of Triangle: ");
        double height = sc.nextDouble();
        s = new Shapes(base, height);
        System.out.println(s.area(base, height, "triangle") + " sq units\n");

        System.out.print("Enter radius of Circle: ");
        double radius = sc.nextDouble();
        s = new Shapes(radius);
        System.out.println(s.areaCircle(radius) + " sq units\n");

        sc.close();
    }
}