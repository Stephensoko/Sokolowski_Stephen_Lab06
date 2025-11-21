import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double gallons = 0, mpg = 0, pricePerGallon = 0;
        boolean valid;

        // Gallons
        valid = false;
        do {
            System.out.print("Enter gallons of gas in tank: ");
            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                in.nextLine();
            }
        } while (!valid);

        // MPG
        valid = false;
        do {
            System.out.print("Enter fuel efficiency (mpg): ");
            if (in.hasNextDouble()) {
                mpg = in.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                in.nextLine();
            }
        } while (!valid);

        // Price per gallon
        valid = false;
        do {
            System.out.print("Enter price per gallon: ");
            if (in.hasNextDouble()) {
                pricePerGallon = in.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                in.nextLine();
            }
        } while (!valid);

        double costPer100Miles = (100 / mpg) * pricePerGallon;
        double maxDistance = gallons * mpg;

        System.out.println("Cost to drive 100 miles: $" + costPer100Miles);
        System.out.println("Max distance with full tank: " + maxDistance + " miles");
    }
}
