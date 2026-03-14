import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int score = 0;
        boolean playAgain;

        do {
            int number = random.nextInt(100) + 1;
            int attempts = 5;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 100");
            System.out.println("You have " + attempts + " attempts");

            while (attempts > 0) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts--;

                if (guess == number) {
                    System.out.println(" Correct! You guessed it.");
                    score++;
                    guessed = true;
                    break;
                } else if (guess < number) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Too High!");
                }
                System.out.println("Attempts left: " + attempts);
            }

            if (!guessed) {
                System.out.println("Out of attempts! Number was: " + number);
            }

            System.out.print("Do you want to play again? (true/false): ");
            playAgain = sc.nextBoolean();

        } while (playAgain);

        System.out.println("Final Score: " + score);
        sc.close();
    }
}