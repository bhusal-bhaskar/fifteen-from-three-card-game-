import java.io.*;
import java.nio.file.*;
import java.util.*;

public class HighScoreManager {
    private static final String FILE_NAME = "highscores.txt";

    public static void recordScores(List<Player> players, int rounds) {
        try {
            List<String> lines = new ArrayList<>();
            for (Player p : players) {
                double avg = (double) p.getTotalScore() / rounds;
                lines.add(String.format("%.2f %s", avg, p.getName()));
            }
            Files.write(Paths.get(FILE_NAME), lines, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (Exception e) {
            System.out.println("Error writing scores.");
        }
    }

    public static void showHighScores() {
        try {
            List<String> all = Files.readAllLines(Paths.get(FILE_NAME));
            all.sort(Comparator.comparingDouble(s -> Double.parseDouble(s.split(" ")[0])));
            System.out.println("\n--- High Scores ---");
            for (int i = 0; i < Math.min(5, all.size()); i++) {
                System.out.println(all.get(i));
            }
        } catch (Exception e) {
            System.out.println("No high scores recorded yet.");
        }
    }
}

