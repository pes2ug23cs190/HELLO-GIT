package OOP;

class AreaCalculator {

    int area(int side) {
        return side * side;
    }


    int area(int length, int width) {
        return length * width;
    }


    double area(double radius) {
        return 3.14 * radius * radius;
    }
}

class AreaDemo {
    public static void main(String[] args) {
        AreaCalculator a = new AreaCalculator();
        System.out.println("Area of square: " + a.area(4));
        System.out.println("Area of rectangle: " + a.area(5, 3));
        System.out.println("Area of circle: " + a.area(2.0));
    }
}