class Shape{
    String name() { return "Shape"; }
    double area() { return 0.0; }
}

class Circle extends Shape{
    private double radius;

    Circle (double radius) {
        this.radius = radius;
    }

    @Override String name() { return "Circle"; }
    @Override double area() { return Math.PI * radius * radius; }
}

class Rectangle extends Shape{
    private double width, height;
    Rectangle (double w, double h) {
        width = w;
        height = h;
    }
    @Override String name() { return "Rectangle"; }
    @Override double area() { return width * height; }
}

class Triangle extends Shape{
    private double base, height;
    Triangle (double b, double h) {
        base = b;
        height = h;
    }
    @Override String name() { return "Triangle"; }
    @Override double area() { return 0.5 * base * height; }
}


public class Main {
    public static void main(String[] args) {
        // One type of variable Shape but many kinds of objects
        Shape[] shapes = {
                new Circle(2),
                new Rectangle(4, 5),
                new Triangle(6, 3)
        };

        // - Shape = the data type of the reference variable.
        //- S = temporary variable representing the current object.
        //- shapes = the array we want to loop through.
        for (Shape S : shapes) {
            System.out.printf("%-10s area = %.2f%n", S.name(), S.area());
        }

    }
}