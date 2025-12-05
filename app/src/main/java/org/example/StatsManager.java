package org.example;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Keeps track of wins and losses per nickname and saves them in a file.
 * Uses a Map<String, int[]> where int[0] = wins, int[1] = losses.
 */
public class StatsManager {

    private static final String STATS_FILE = "player_stats.txt";

    // key: lowercase nickname, value: [wins, losses]
    private Map<String, int[]> stats = new HashMap<String, int[]>();

    public StatsManager() {
        loadFromFile();
    }

    private String makeKey(String name) {
        return name.trim().toLowerCase();
    }

    public int[] getStats(String nickname) {
        String key = makeKey(nickname);
        int[] record = stats.get(key);
        if (record == null) {
            // return 0,0 if not seen before
            return new int[]{0, 0};
        }
        // Return a copy so caller can't change our map accidentally
        return new int[]{record[0], record[1]};
    }

    public void recordGame(String winnerName, String loserName) {
        if (winnerName == null || loserName == null) {
            return;
        }

        String winnerKey = makeKey(winnerName);
        String loserKey = makeKey(loserName);

        int[] winnerStats = stats.get(winnerKey);
        if (winnerStats == null) {
            winnerStats = new int[]{0, 0};
            stats.put(winnerKey, winnerStats);
        }

        int[] loserStats = stats.get(loserKey);
        if (loserStats == null) {
            loserStats = new int[]{0, 0};
            stats.put(loserKey, loserStats);
        }

        winnerStats[0]++; // wins
        loserStats[1]++;  // losses

        saveToFile();
    }

    private void loadFromFile() {
        File f = new File(STATS_FILE);
        if (!f.exists()) {
            return;
        }

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(f));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(";");
                if (parts.length != 3) continue;

                String key = parts[0];
                int wins = Integer.parseInt(parts[1]);
                int losses = Integer.parseInt(parts[2]);

                stats.put(key, new int[]{wins, losses});
            }
        } catch (Exception e) {
            // could print an error if needed
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException ignored) {}
            }
        }
    }

    private void saveToFile() {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(STATS_FILE));
            for (Map.Entry<String, int[]> entry : stats.entrySet()) {
                String key = entry.getKey();
                int[] record = entry.getValue();
                writer.write(key + ";" + record[0] + ";" + record[1]);
                writer.newLine();
            }
        } catch (IOException e) {
            // could print an error if needed
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException ignored) {}
            }
        }
    }
}


