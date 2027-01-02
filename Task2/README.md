# Task 2 – Number Guessing Game

## Overview
A Java console game in which the computer generates a random number between 1 and 100. The player tries to guess the number within seven attempts.

A browser-based version of the game is also included.

## Features
- Generates a random number from 1 to 100 for each round.
- Allows up to seven guesses per round.
- Gives Too high or Too low hints after each incorrect guess.
- Validates console input so non-numeric entries are handled safely.
- Awards more points when the player guesses correctly in fewer attempts.
- Maintains a cumulative score across replayed rounds.
- Offers the option to play again.

## Technologies
- Java 17+
- Java Random for number generation
- Java Scanner for user input
- HTML, CSS, and JavaScript for the browser version

## Project Files
- NumberGuessingGame.java – Java console implementation.
- index.html, style.css, script.js – browser-based game interface.
- Screen-recording files – demonstration videos.

## Run the Java Application
From the repository root:

```bash
cd Task2
javac NumberGuessingGame.java
java NumberGuessingGame
```

## Run the Browser Version
Open Task2/index.html in a modern web browser. No server or additional package installation is required.

## How to Play
1. Start the game. The computer selects a secret number between 1 and 100.
2. Enter a guess.
3. Follow the hint: Too high means enter a lower number; Too low means enter a higher number.
4. Guess correctly within seven attempts to win the round.
5. Choose Play again in the browser version, or enter y in the console version, to start another round.

## Scoring
A successful round awards:

```text
Score = (8 - number of attempts) × 10
```

For example, guessing correctly on the first attempt earns 70 points. The score is added to the cumulative total. An unsuccessful round earns no points.

## Notes
The game runs locally and does not require a database or external service. The score is held in memory and resets when the application is restarted or the browser page is refreshed.