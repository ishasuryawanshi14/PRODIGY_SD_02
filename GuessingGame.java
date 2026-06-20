import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int userGuess;
        int attempts = 0;

        System.out.println("=================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("=================================");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Can you guess it?");
        System.out.println();

        while (true) {

            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < secretNumber) {
                System.out.println("Guess is too low. Try a bigger number!");
            }
            else if (userGuess > secretNumber) {
                System.out.println(" Guess is too high. Try a smaller number!");
            }
            else {
                System.out.println();
                System.out.println(" Congratulations!");
                System.out.println("You guessed the correct number: " + secretNumber);
                System.out.println("Total attempts: " + attempts);
                break;
            }
        }

        sc.close();
    }
}