import java.io.*;

public class Task2 {

    public static void main(String[] args) throws IOException {
        try (BufferedReader ellipse = new BufferedReader(new InputStreamReader(Task2.class.getClassLoader().getResourceAsStream(args[0])));
             BufferedReader points = new BufferedReader(new InputStreamReader(Task2.class.getClassLoader().getResourceAsStream(args[1])))) {
            String[] center = ellipse.readLine().split(" ");
            double centerX = Double.parseDouble(center[0]);
            double centerY = Double.parseDouble(center[1]);

            String[] radius = ellipse.readLine().split(" ");
            double radiusX = Double.parseDouble(radius[0]);
            double radiusY = Double.parseDouble(radius[1]);

            String point;
            while ((point = points.readLine()) != null) {
                String[] coor = point.split(" ");
                double x = Double.parseDouble(coor[0]);
                double y = Double.parseDouble(coor[1]);

                double result = ((x - centerX) * (x - centerX)) / (radiusX * radiusX) + ((y - centerY) * (y - centerY)) / (radiusY * radiusY);

                if (Math.abs(result - 1.0) < 0.0000001) {
                    System.out.println(0);
                } else if (result < 1.0) {
                    System.out.println(1);
                } else {
                    System.out.println(2);
                }
            }

        }
    }

}
