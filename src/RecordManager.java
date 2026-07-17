import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

class RecordManager {
    private static final String fileName = "players_records.txt";

    public static void saveRecord(String name, int score, String word, String result) {
        try {
            FileWriter fw = new FileWriter(fileName, true);
            fw.write(name + "," + score + "," + word + "," + result + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println(">> Error: Record could not be saved.");
        }
    }

    public static void showRecords() {
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("\n>> No records found yet. Play a game first!\n");
            return;
        }

        try {
            Scanner reader = new Scanner(file);
            System.out.println("\n=============================================================");
            System.out.println("                    ALL PLAYER RECORDS                       ");
            System.out.println("=============================================================");
            System.out.printf("| %-15s | %-7s | %-15s | %-6s |\n", "Name", "Score", "Word", "Result");
            System.out.println("-------------------------------------------------------------");

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split(",");

                if (data.length == 4) {
                    System.out.printf("| %-15s | %-7s | %-15s | %-6s |\n", data[0], data[1], data[2], data[3]);
                }
            }

            System.out.println("=============================================================\n");
            reader.close();
        } catch (IOException e) {
            System.out.println(">> Error: Records could not be displayed.");
        }
    }

    public static void showLeaderboard() {
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("\n>> No leaderboard found yet. Play a game first!\n");
            return;
        }

        ArrayList<PlayerRecord> records = new ArrayList<>();

        try {
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split(",");

                if (data.length == 4) {
                    records.add(new PlayerRecord(data[0], Integer.parseInt(data[1]), data[2], data[3]));
                }
            }

            reader.close();

            // Bubble sort logic remains exactly the same
            for (int i = 0; i < records.size() - 1; i++) {
                for (int j = 0; j < records.size() - i - 1; j++) {
                    if (records.get(j).score < records.get(j + 1).score) {
                        PlayerRecord temp = records.get(j);
                        records.set(j, records.get(j + 1));
                        records.set(j + 1, temp);
                    }
                }
            }

            System.out.println("\n==================================================================");
            System.out.println("                           LEADERBOARD                            ");
            System.out.println("==================================================================");
            System.out.printf("| %-4s | %-15s | %-7s | %-15s | %-6s |\n", "Rank", "Name", "Score", "Word", "Result");
            System.out.println("------------------------------------------------------------------");

            for (int i = 0; i < records.size(); i++) {
                System.out.printf("| %-4d | %-15s | %-7d | %-15s | %-6s |\n",
                        (i + 1), records.get(i).name, records.get(i).score, records.get(i).word, records.get(i).result);
            }

            System.out.println("==================================================================\n");

        } catch (IOException e) {
            System.out.println(">> Error: Leaderboard could not be displayed.");
        }
    }
}

class PlayerRecord {
    String name;
    int score;
    String word;
    String result;

    public PlayerRecord(String name, int score, String word, String result) {
        this.name = name;
        this.score = score;
        this.word = word;
        this.result = result;
    }
}