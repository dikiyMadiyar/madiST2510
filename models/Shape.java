package models;

import java.util.ArrayList;

public class Shape {

    ArrayList<Point> points;

    public Shape() {
        points = new ArrayList<>();
    }

    public void add(Point p) {
        points.add(p);
    }

    public double perimeter() {
        double total = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = (i == points.size() - 1) ? points.get(0) : points.get(i + 1);
            total += current.getDistance(next);
        }
        return total;
    }

    public double longestSide() {
        double max = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = (i == points.size() - 1) ? points.get(0) : points.get(i + 1);
            double side = current.getDistance(next);
            if (side > max) max = side;
        }
        return max;
    }

    public double averageSide() {
        if (points.size() == 0) return 0;
        return perimeter() / points.size();
    }
}