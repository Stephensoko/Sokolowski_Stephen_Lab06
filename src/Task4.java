import java.util.Scanner;
import java.util.Random;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();
        int number = rnd.nextInt(10) + 1;
        int guess = 0;
        boolean valid = false;

        do {
            System.out.print("Guess a number between 1 and 10: ");
            if (in.hasNextInt()) {
                guess = in.nextInt();
                if (guess >= 1 && guess <= 10) {
                    valid = true;
                } else {
                    System.out.println("Number must be 1-10.");
                }
            } else {
                System.out.println("Invalid input.");
                in.nextLine();
            }
        } while (!valid);

        System.out.println("The number was: " + number);
        if (guess < number) System.out.println("Your guess was too low.");
        else if (guess > number) System.out.println("Your guess was too high.");
        else System.out.println("Congratulations! You guessed it!");
    }
}
