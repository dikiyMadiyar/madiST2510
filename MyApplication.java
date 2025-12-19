import models.Point;
import models.Shape;

import java.io.File;
import java.util.Scanner;

public class MyApplication {

    public static void main(String[] args) {

        Shape shape = new Shape();

        try {
            File file = new File("C:\\Users\\bisen\\Downloads\\assignment1se2313-main\\assignment1se2313-main\\src\\source");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNext()) {
                double x = scanner.nextDouble();
                double y = scanner.nextDouble();
                Point p = new Point(x, y);
                shape.add(p);
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("File not found or reading error");
        }

        double peri = shape.perimeter();
        double longest = shape.longestSide();
        double avg = shape.averageSide();

        System.out.println("Perimeter = " + peri);
        System.out.println("Longest side = " + longest);
        System.out.println("Average side = " + avg);
    }
}