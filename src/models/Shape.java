package models;
import java.util.ArrayList;
public class Shape {
    private ArrayList<Point> points = new ArrayList<>();
    public void addPoint(Point point) {
        points.add(point);
    }
    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < points.size() - 1; i++) {
            perimeter += points.get(i).distance(points.get(i + 1));
        }
        //
        perimeter += points.get(points.size() - 1).distance(points.get(0));
        return perimeter;
    }
    public double getAverageSide() {
        return calculatePerimeter() / points.size();
    }
    public double getLongest() {
        double longest = 0;
        for (int i = 0; i < points.size() - 1; i++) {
            double current = points.get(i).distance(points.get(i + 1));
            if (current > longest) {
                longest = current;
            }
        }
        double lastSide = points.get(points.size() - 1).distance(points.get(0));
        if (lastSide > longest) {
            longest = lastSide;
        }
        return longest;
    }
}