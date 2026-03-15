import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int number = random.nextInt(100) + 1; // random number between 1 and 100
        int guess;
        int attempts = 0;
        int maxAttempts = 5;
        System.out.println("Guess the number between 1 and 100");
        System.out.println("You have " + maxAttempts + " attempts.");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < number) {
                System.out.println("Too low!");
            }
            else if (guess > number) {
                System.out.println("Too high!");
            }
            else {
                System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                sc.close();
                return;
            }
        }
        System.out.println("Out of attempts! The correct number was " + number);
        sc.close();
    }
}