import java.util.*;

public class AdvancedNumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int highScore = 0;
        char playAgain;

        System.out.println("===== WELCOME TO THE NUMBER GAME =====");

        do {
            int number = rand.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 10;
            int guess;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts!");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess < number) {
                    System.out.println("Too Low!");
                } else if (guess > number) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Correct! You guessed in " + attempts + " attempts.");
                    guessedCorrectly = true;
                    break;
                }
            }

            if (!guessedCorrectly) {
                System.out.println("You lost! The correct number was: " + number);
            }

            int score = guessedCorrectly ? (maxAttempts - attempts + 1) * 10 : 0;
            System.out.println("Your Score: " + score);

            if (score > highScore) {
                highScore = score;
            }

            System.out.println("High Score: " + highScore);

            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("Thank you for playing!");
    }
}