package one;

import java.util.*;
import java.io.*;

public class GMN {

    public static void main(String[] args) {
        Scanner iKeyboard = new Scanner(System.in);
        int totalScore = 0;
        int currentLevel = 1;
        
        int maxRange = 10;
        int attempts = 4;

        System.out.println("--- SCALING CHALLENGE ---");
        showTopThree(); // 🏆 Display the leaderboard immediately
        
        System.out.print("\nEnter your name to begin: ");
        String userName = iKeyboard.nextLine();

        boolean playing = true;
        while (playing) {
            System.out.println("\n--- LEVEL " + currentLevel + " ---");
            int result = playGame(iKeyboard, maxRange, attempts);

            if (result < -1) {
                int targetLevel = Math.abs(result);
                System.out.println("🤫 WARP SPEED: Skipping to Level " + targetLevel);
                
                currentLevel = targetLevel;
                maxRange = 10;
                for (int i = 1; i < currentLevel; i++) {
                    maxRange += (i * 20); 
                }
                
                if (currentLevel < 5) {
                    attempts = 4 + ((currentLevel - 1) * 2);
                } else {
                    attempts = 12; 
                }
                
                totalScore += 100;
                continue; 
            } 
            else if (result > 0) {
                int pointsGained = result * (currentLevel * 10);
                totalScore += pointsGained;
                System.out.println("🎉 Level Clear! + " + pointsGained + " points.");
            } else {
                playing = false;
                break;
            }

            if (askToContinue(iKeyboard, currentLevel + 1)) {
                maxRange += (currentLevel * 20); 
                currentLevel++;
                if (currentLevel < 5) {
                    attempts += 2;   
                }
            } else {
                playing = false;
            }
        }

        System.out.println("\n🏁 Final Score for " + userName + ": " + totalScore);
        saveScore(userName, totalScore, currentLevel);
        iKeyboard.close();
    }

    // ✅ NEW: Shows the current Top 3 from the file
    public static void showTopThree() {
        File file = new File("highscores.txt");
        if (!file.exists()) return;

        System.out.println("\n🏆 CURRENT LEADERS:");
        try (Scanner fileReader = new Scanner(file)) {
            int count = 0;
            while (fileReader.hasNextLine() && count < 3) {
                System.out.println((count + 1) + ". " + fileReader.nextLine());
                count++;
            }
        } catch (IOException e) {
            System.out.println("Could not load leaderboard.");
        }
    }

    public static int playGame(Scanner iKeyboard, int maxNumber, int attempts) {
        int iAnswer = (int) (Math.random() * (maxNumber + 1));
        int iAttempt = attempts;

        System.out.println("Guess 0-" + maxNumber + ". Tries: " + iAttempt);

        while (iAttempt > 0) {
            System.out.print("Enter guess (or GOTO): ");
            String input = iKeyboard.next();

            if (input.equalsIgnoreCase("GOTO")) {
                if (iKeyboard.hasNextInt()) {
                    int target = iKeyboard.nextInt();
                    return -target;
                }
            }

            try {
                int iGuess = Integer.parseInt(input);
                if (iGuess == iAnswer) {
                    System.out.println("✅ Correct!");
                    return iAttempt;
                } else {
                    iAttempt--;
                    if (iAttempt > 0) {
                        System.out.println("Wrong! " + (iGuess < iAnswer ? "Higher" : "Lower"));
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input.");
            }
        }
        return 0;
    }

    public static boolean askToContinue(Scanner iKeyboard, int nextLevel) {
        iKeyboard.nextLine(); 
        while (true) {
            System.out.print("Continue to Level " + nextLevel + "? (Y/N): ");
            String choice = iKeyboard.nextLine().trim().toUpperCase();
            if (choice.equals("Y")) return true;
            if (choice.equals("N")) return false;
        }
    }

    static class ScoreEntry implements Comparable<ScoreEntry> {
        String name;
        int score;
        int level;

        ScoreEntry(String name, int score, int level) {
            this.name = name; this.score = score; this.level = level;
        }

        @Override
        public int compareTo(ScoreEntry other) {
            // 1. First, compare by Level (Higher level = Better)
            if (this.level != other.level) {
                return Integer.compare(other.level, this.level);
            }
            // 2. If levels are the same, compare by Score
            return Integer.compare(other.score, this.score);
        }

        @Override
        public String toString() {
            return name + " | Score: " + score + " | Level Reached: " + level;
        }
    }


    public static void saveScore(String name, int score, int level) {
        List<ScoreEntry> scores = new ArrayList<>();
        scores.add(new ScoreEntry(name, score, level));

        File file = new File("highscores.txt");
        if (file.exists()) {
            try (Scanner fileReader = new Scanner(file)) {
                while (fileReader.hasNextLine()) {
                    String line = fileReader.nextLine();
                    String[] parts = line.split(" \\| ");
                    if (parts.length == 3) {
                        String n = parts[0];
                        int s = Integer.parseInt(parts[1].replace("Score: ", ""));
                        int l = Integer.parseInt(parts[2].replace("Level Reached: ", ""));
                        scores.add(new ScoreEntry(n, s, l));
                    }
                }
            } catch (Exception e) { }
        }

        Collections.sort(scores);

        try (PrintWriter out = new PrintWriter(new FileWriter("highscores.txt", false))) {
            int count = Math.min(10, scores.size());
            for (int i = 0; i < count; i++) {
                out.println(scores.get(i).toString());
            }
            System.out.println("💾 Leaderboard updated!");
        } catch (IOException e) {
            System.out.println("❌ File error.");
        }
    }
}
