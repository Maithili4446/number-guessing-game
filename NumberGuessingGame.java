import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        final int MIN = 1;
        final int MAX = 100;
        final int MAX_ATTEMPTS = 7;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("I'm thinking of a number between " + MIN + " and " + MAX + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts.\n");

        boolean playAgain = true;

        while (playAgain) {
            int secret = random.nextInt(MAX - MIN + 1) + MIN;
            int attempts = 0;
            boolean won = false;

            while (attempts < MAX_ATTEMPTS) {
                System.out.print("Attempt " + (attempts + 1) + "/" + MAX_ATTEMPTS + " - Enter your guess: ");

                // Input validation: make sure the user typed a whole number
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    scanner.next(); // discard the bad input
                    continue;       // doesn't count as an attempt
                }

                int guess = scanner.nextInt();

                if (guess < MIN || guess > MAX) {
                    System.out.println("Out of range! Guess between " + MIN + " and " + MAX + ".");
                    continue;
                }

                attempts++;

                if (guess == secret) {
                    System.out.println("Correct! You got it in " + attempts + " attempt(s).");
                    won = true;
                    break;
                } else if (guess < secret) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
            }

            if (!won) {
                System.out.println("Out of attempts. The number was " + secret + ".");
            }

            System.out.print("\nPlay again? (y/n): ");
            String answer = scanner.next();
            playAgain = answer.equalsIgnoreCase("y");
            System.out.println();
        }

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
