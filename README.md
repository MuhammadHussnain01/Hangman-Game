# Hangman Game 🎮

A classic, terminal-based Hangman game developed in Java. 

## Features
- **Dynamic Word Bank:** Randomly selects words from a wide variety of categories including technology, animals, countries, sports, and more.
- **Scoring System:** Calculates scores based on unique correct letters guessed, remaining guesses, and remaining warnings.
- **Player Records:** Saves player records including their name, score, the secret word, and the game outcome (Won/Lost) to a local text file (`players_records.txt`).
- **Leaderboard:** Displays a ranked leaderboard of all players, sorted by their highest scores.
- **Interactive Gameplay:** Provides users with real-time feedback, tracked guessed letters, remaining warnings, and an ASCII art hangman drawing.

## Project Structure
The source code resides in the `src` directory and consists of the following key classes:
- **`Main.java`**: The entry point of the game, handling the main menu and user navigation.
- **`HangmanGame.java`**: Core game logic including word guessing, input validation, score calculation, and hangman ASCII rendering.
- **`RecordManager.java`**: File I/O operations for saving player records and retrieving/sorting data for the leaderboard.
- **`WordBank.java`**: A utility class that stores a large array of diverse words and provides a random word for each new game session.

## Getting Started

### Prerequisites
- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) (version 8 or higher) installed on your system.
- A terminal or command-line interface.

### Compilation and Execution
1. Clone the repository or download the source code.
2. Open your terminal and navigate to the `src` directory of the project:
   ```bash
   cd "path/to/HangMan Game/src"
   ```
3. Compile all Java files using `javac`:
   ```bash
   javac *.java
   ```
4. Run the `Main` class to start the application:
   ```bash
   java Main
   ```

## How to Play
1. **Launch the Game:** Run the application and select `[1] Play Game` from the main menu.
2. **Enter Name:** Input your player name.
3. **Guessing:** The system will select a secret word and display its length. You will start with a set number of guesses (based on word length) and 4 warnings.
4. **Make a Guess:** Enter one letter at a time. 
   - If the guess is correct, the letter will be revealed in the word.
   - If incorrect, you will lose a guess, and the hangman figure will progress.
   - If you enter an invalid character or guess a letter you've already tried, you will lose a warning (or a guess if no warnings are left).
5. **Winning/Losing:** Win by guessing all the letters correctly before running out of guesses. Lose if you run out of guesses and the hangman figure is fully drawn.
6. **Check Leaderboard:** After playing, return to the main menu and select `[3] Show Leaderboard` to see how you rank against other players!

## License
This project is open-source and available for educational purposes. Feel free to modify, enhance, and learn from the code!
