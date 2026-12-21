package day4;

import java.util.Scanner;

class Point {
    private final double x;
    private final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}

class Line implements Comparable<Line> {
    private final Point start;
    private final Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public double getLength() {
        double dx = end.getX() - start.getX();
        double dy = end.getY() - start.getY();
        return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Line)) return false;
        Line other = (Line) obj;
        return Double.valueOf(this.getLength()).equals(other.getLength());
    }

    @Override
    public int compareTo(Line other) {
        return Double.compare(this.getLength(), other.getLength());
    }
}

public class LineComparisonOOP {
    public static void main(String[] args) {
        System.out.println("Welcome to Line Comparison Computation Program (OOP - UC4)");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter coordinates for Line 1 (x1 y1 x2 y2):");
        Point p1 = new Point(scanner.nextDouble(), scanner.nextDouble());
        Point p2 = new Point(scanner.nextDouble(), scanner.nextDouble());
        Line line1 = new Line(p1, p2);

        System.out.println("Enter coordinates for Line 2 (x1 y1 x2 y2):");
        Point p3 = new Point(scanner.nextDouble(), scanner.nextDouble());
        Point p4 = new Point(scanner.nextDouble(), scanner.nextDouble());
        Line line2 = new Line(p3, p4);

        System.out.println("Length of Line 1: " + line1.getLength());
        System.out.println("Length of Line 2: " + line2.getLength());

        if (line1.equals(line2)) {
            System.out.println("Both lines are EQUAL (using equals).");
        } else {
            System.out.println("Both lines are NOT EQUAL (using equals).");
        }

        int cmp = line1.compareTo(line2);
        if (cmp == 0) {
            System.out.println("Line 1 is equal to Line 2 (using compareTo).");
        } else if (cmp > 0) {
            System.out.println("Line 1 is greater than Line 2 (using compareTo).");
        } else {
            System.out.println("Line 1 is less than Line 2 (using compareTo).");
        }

        scanner.close();
    }
}