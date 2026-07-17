import java.util.ArrayList;
import java.util.Scanner;

class HangmanGame {
    private String playerName;
    private String secretWord;
    private int totalGuesses;
    private int guessesLeft;
    private int warningsLeft;
    private ArrayList<Character> guessedLetters;

    public HangmanGame(String playerName) {
        this.playerName = playerName;
        secretWord = WordBank.getRandomWord().toLowerCase();
        totalGuesses = (int) Math.round(secretWord.length() * 1.5);
        guessesLeft = totalGuesses;
        warningsLeft = 4;
        guessedLetters = new ArrayList<>();
    }

    public void startGame() {
        Scanner input = new Scanner(System.in);

        System.out.println("\n*****************************************");
        System.out.println("      Welcome to Hangman, " + playerName + "!");
        System.out.println("*****************************************");
        System.out.println(">> I am thinking of a " + secretWord.length() + " letter word.");
        System.out.println(">> You have " + guessesLeft + " guesses and " + warningsLeft + " warnings.");

        while (guessesLeft > 0) {
            System.out.println("\n-----------------------------------------");
            printHangman();

            System.out.println("\n[Status] Guesses left: " + guessesLeft + " | Warnings left: " + warningsLeft);
            System.out.println("[Word]   " + getGuessedWord());
            System.out.println("[Used]   " + guessedLetters);
            System.out.print("\n> Please guess a letter: ");

            String userInput = input.next().toLowerCase();

            if (userInput.length() != 1 || !Character.isLetter(userInput.charAt(0))) {
                handleInvalidInput("Oops! That is not a valid letter.");
                continue;
            }

            char guess = userInput.charAt(0);

            if (guessedLetters.contains(guess)) {
                handleInvalidInput("Oops! You've already guessed that letter.");
                continue;
            }

            guessedLetters.add(guess);

            if (secretWord.indexOf(guess) >= 0) {
                System.out.println("✓ Good guess!");
            } else {
                guessesLeft--;
                System.out.println("✗ Oops! That letter is not in my word.");
            }

            if (isWordGuessed()) {
                int score = calculateScore();
                System.out.println("\n=========================================");
                printHangman();
                System.out.println("\n          *** YOU WON! *** ");
                System.out.println("=========================================");
                System.out.println("The correct word was : " + secretWord);
                System.out.println("Your Final Score     : " + score);
                System.out.println("=========================================\n");
                RecordManager.saveRecord(playerName, score, secretWord, "Won");
                return;
            }
        }

        int score = calculateScore();
        System.out.println("\n=========================================");
        printHangman();
        System.out.println("\n          *** GAME OVER *** ");
        System.out.println("=========================================");
        System.out.println("Sorry, you lost!");
        System.out.println("The correct word was : " + secretWord);
        System.out.println("Your Final Score     : " + score);
        System.out.println("=========================================\n");
        RecordManager.saveRecord(playerName, score, secretWord, "Lost");
    }

    private void handleInvalidInput(String message) {
        if (warningsLeft > 0) {
            warningsLeft--;
            System.out.println("! " + message);
            System.out.println("! Warnings left: " + warningsLeft);
        } else {
            guessesLeft--;
            System.out.println("! " + message);
            System.out.println("! No warnings left, so you lose one guess.");
        }
    }

    private String getGuessedWord() {
        String result = "";

        for (int i = 0; i < secretWord.length(); i++) {
            char ch = secretWord.charAt(i);

            if (guessedLetters.contains(ch)) {
                result += ch + " ";
            } else {
                result += "_ ";
            }
        }

        return result;
    }

    private boolean isWordGuessed() {
        for (int i = 0; i < secretWord.length(); i++) {
            if (!guessedLetters.contains(secretWord.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private int calculateScore() {
        int uniqueCorrectLetters = 0;

        for (int i = 0; i < secretWord.length(); i++) {
            char ch = secretWord.charAt(i);

            if (guessedLetters.contains(ch) && !isCountedBefore(ch, i)) {
                uniqueCorrectLetters++;
            }
        }

        return (uniqueCorrectLetters * 10) + (guessesLeft * 5) + (warningsLeft * 2);
    }

    private boolean isCountedBefore(char ch, int currentIndex) {
        for (int i = 0; i < currentIndex; i++) {
            if (secretWord.charAt(i) == ch) {
                return true;
            }
        }
        return false;
    }

    private void printHangman() {
        int guessesLost = totalGuesses - guessesLeft;
        int stage = (guessesLost * 5) / totalGuesses;

        if (guessesLeft == 0) {
            stage = 5;
        }

        if (stage > 5) {
            stage = 5;
        }

        switch (stage) {
            case 1:
                System.out.println("  ________");
                System.out.println("  |      |");
                System.out.println("  |");
                System.out.println("  |");
                System.out.println("  |");
                System.out.println(" _|_");
                break;

            case 2:
                System.out.println("  ________");
                System.out.println("  |      |");
                System.out.println("  |      O");
                System.out.println("  |");
                System.out.println("  |");
                System.out.println(" _|_");
                break;

            case 3:
                System.out.println("  ________");
                System.out.println("  |      |");
                System.out.println("  |      O");
                System.out.println("  |     /|\\");
                System.out.println("  |");
                System.out.println(" _|_");
                break;

            case 4:
                System.out.println("  ________");
                System.out.println("  |      |");
                System.out.println("  |      O");
                System.out.println("  |     /|\\");
                System.out.println("  |      |");
                System.out.println(" _|_");
                break;

            case 5:
                System.out.println("  ________");
                System.out.println("  |      |");
                System.out.println("  |      O");
                System.out.println("  |     /|\\");
                System.out.println("  |      |");
                System.out.println(" _|_    / \\");
                break;
        }
    }
}