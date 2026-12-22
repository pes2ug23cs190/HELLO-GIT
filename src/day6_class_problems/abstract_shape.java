package day6_class_problems;

abstract class abstract_shape {
    private final String name;

    abstract_shape(String name) {
        this.name = name;
    }

    abstract double area();

    String describe() {
        return name + " with area " + String.format("%.2f", area());
    }
}

class Circle extends abstract_shape {
    private final double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends abstract_shape {
    private final double length, width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        abstract_shape[] shapes = {
                new Circle(5),
                new Rectangle(5, 6)
        };

        for (abstract_shape s : shapes) {
            System.out.println(s.describe());
        }
    }
}