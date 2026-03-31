interface Shape{
  double getArea();
}

class Rectangle implements Shape {
    private final double width; 
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

class Circle implements Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

public class AreaCalculatorFixed {
    public double calculateArea(Shape shape) {
        return shape.getArea();
    }
}