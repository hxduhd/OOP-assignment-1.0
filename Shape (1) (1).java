package models;
import java.util.ArrayList;
public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> points = new ArrayList<>();
    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }
    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimeter = 0;
        int size = points.size();

        for (int i = 0; i < size; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % size);
            perimeter += current.distance(next);
        }

        return perimeter;
    }
    // getAverageSide()
    public double getAverageSide() {
        if (points.isEmpty()) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongest() {
        double maxSide = 0;
        int size = points.size();

        for (int i = 0; i < size; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % size);
            double dist = current.distance(next);

            if (dist > maxSide) {
                maxSide = dist;
            }
        }

        return maxSide;
    }
}
