import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        boolean playAgain = true;

        while (playAgain) {
            int numberToGuess = random.nextInt(100) + 1; // 1 to 100
            int attemptsLeft = 7;
            boolean guessedCorrectly = false;

            System.out.println("\n--- New Round Started ---");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + attemptsLeft + " attempts");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attemptsLeft--;

                if (guess == numberToGuess) {
                    System.out.println("🎉 Correct! You guessed the number.");
                    score++;
                    guessedCorrectly = true;
                    break;
                } else if (guess > numberToGuess) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }

                System.out.println("Attempts left: " + attemptsLeft);
            }

            if (!guessedCorrectly) {
                System.out.println("❌ You lost! The number was: " + numberToGuess);
            }

            System.out.print("Do you want to play again? option 1.yes 2.no: ");
            sc.nextLine(); // consume newline
            int choice = sc.nextInt();

            if (choice==2) {
                playAgain = false;
            }
        }

        System.out.println("\nGame Over!");
        System.out.println("Your Score (Rounds Won): " + score);
        sc.close();
    }
}

