import javax.swing.JOptionPane;
import java.util.Random;

public class GuessTheNumber {

    public static void main(String[] args) {
        int totalScore = 0;
        int maxAttempts = 10;
        int totalRounds = 0;
        boolean playAgain = true;

        JOptionPane.showMessageDialog(null, 
                "Welcome to the Guess the Number Game!\n\n" +
                "Rules:\n" +
                "- I will think of a number between 1 and 100.\n" +
                "- You have " + maxAttempts + " attempts to guess it.\n" +
                "- The fewer attempts you use, the more points you score.\n\n" +
                "Let's get started!", 
                "Guess the Number", 
                JOptionPane.INFORMATION_MESSAGE);

        while (playAgain) {
            totalRounds++;
            int attempts = 0;
            Random random = new Random();
            int targetNumber = random.nextInt(100) + 1; // Generates a number between 1 and 100
            boolean guessedCorrectly = false;
            
            while (attempts < maxAttempts) {
                String input = JOptionPane.showInputDialog(null, 
                        "Round " + totalRounds + "\n" +
                        "Attempt " + (attempts + 1) + " of " + maxAttempts + "\n\n" +
                        "Enter your guess (1 - 100):", 
                        "Guess the Number", 
                        JOptionPane.QUESTION_MESSAGE);
                
                // If user clicks Cancel or closes the dialog box
                if (input == null) {
                    int exitChoice = JOptionPane.showConfirmDialog(null, 
                            "Are you sure you want to exit the game?", 
                            "Exit", 
                            JOptionPane.YES_NO_OPTION);
                    
                    if (exitChoice == JOptionPane.YES_OPTION) {
                        playAgain = false;
                        break;
                    } else {
                        continue;
                    }
                }

                int guess;
                try {
                    guess = Integer.parseInt(input.trim());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, 
                            "Invalid input. Please enter a valid integer number.", 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                if (guess < 1 || guess > 100) {
                    JOptionPane.showMessageDialog(null, 
                            "Please enter a number within the valid range (1 - 100).", 
                            "Invalid Range", 
                            JOptionPane.WARNING_MESSAGE);
                    continue;
                }

                attempts++;

                if (guess == targetNumber) {
                    guessedCorrectly = true;
                    // Score calculation: more points for fewer attempts
                    int points = (maxAttempts - attempts + 1) * 10; 
                    totalScore += points;
                    
                    JOptionPane.showMessageDialog(null, 
                            "Congratulations! You guessed the number in " + attempts + " attempt(s).\n" +
                            "You earned " + points + " points in this round.", 
                            "Correct Guess!", 
                            JOptionPane.INFORMATION_MESSAGE);
                    break;
                } else if (guess < targetNumber) {
                    JOptionPane.showMessageDialog(null, 
                            "Your guess is too low.", 
                            "Hint", 
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, 
                            "Your guess is too high.", 
                            "Hint", 
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }

            // If the user ran out of attempts and didn't guess it or exit early
            if (!guessedCorrectly && playAgain) {
                JOptionPane.showMessageDialog(null, 
                        "Sorry, you've run out of attempts! The correct number was " + targetNumber + ".", 
                        "Round Over", 
                        JOptionPane.INFORMATION_MESSAGE);
            }

            // Ask if they want to play another round, as long as they haven't explicitly quit
            if (playAgain) {
                int nextRoundChoice = JOptionPane.showConfirmDialog(null, 
                        "Your current total score is " + totalScore + " after " + totalRounds + " round(s).\n" +
                        "Would you like to play another round?", 
                        "Next Round?", 
                        JOptionPane.YES_NO_OPTION);
                
                if (nextRoundChoice != JOptionPane.YES_OPTION) {
                    playAgain = false;
                }
            }
        }

        JOptionPane.showMessageDialog(null, 
                "Thank you for playing!\n\n" +
                "Total Rounds Played: " + totalRounds + "\n" +
                "Final Score: " + totalScore, 
                "Game Over", 
                JOptionPane.INFORMATION_MESSAGE);
    }
}
