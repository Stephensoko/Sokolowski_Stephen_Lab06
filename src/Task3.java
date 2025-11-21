import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double width = 0, height = 0;
        boolean valid;

        // Width
        valid = false;
        do {
            System.out.print("Enter rectangle width: ");
            if (in.hasNextDouble()) {
                width = in.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                in.nextLine();
            }
        } while (!valid);

        // Height
        valid = false;
        do {
            System.out.print("Enter rectangle height: ");
            if (in.hasNextDouble()) {
                height = in.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                in.nextLine();
            }
        } while (!valid);

        double area = width * height;
        double perimeter = 2 * (width + height);
        double diagonal = Math.sqrt(width * width + height * height);

        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
        System.out.println("Diagonal: " + diagonal);
    }
}
