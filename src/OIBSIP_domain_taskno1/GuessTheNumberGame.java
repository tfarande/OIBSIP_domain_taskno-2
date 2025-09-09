package OIBSIP_domain_taskno1;

import java.util.Scanner;
import java.util.Random;

public class GuessTheNumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        int maxRounds = 3;
        int maxAttempts = 7;
        int score = 0;

        System.out.println("Welcome to Guess the Number!");
        System.out.println("You have " + maxRounds + " rounds, with " + maxAttempts + " attempts per round.");

        for (int round = 1; round <= maxRounds; round++) {
            int numberToGuess = rand.nextInt(100) + 1;
            int attemptsLeft = maxAttempts;
            boolean guessed = false;

            System.out.println("\nRound " + round + ":");

            while (attemptsLeft > 0 && !guessed) {
                System.out.print("Enter your guess (1-100): ");
                int userGuess = scanner.nextInt();

                if (userGuess == numberToGuess) {
                    System.out.println("Congratulations! You guessed the number.");
                    int pointsEarned = attemptsLeft * 10; // More points for fewer attempts
                    score += pointsEarned;
                    System.out.println("Points for this round: " + pointsEarned);
                    guessed = true;
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
                attemptsLeft--;
                if (!guessed && attemptsLeft > 0) {
                    System.out.println("Attempts left: " + attemptsLeft);
                }
            }

            if (!guessed) {
                System.out.println("Better luck next time! The number was: " + numberToGuess);
            }
            System.out.println("Current score: " + score);
        }

        System.out.println("\nGame over. Final score: " + score);

        scanner.close();
    }
}
