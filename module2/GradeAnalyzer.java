import java.io.*; 
import java.util.ArrayList;
 
public class GradeAnalyzer {
    static int invalidCount = 0;
 
    public static void main(String[] args) {
        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores("scores.txt");
        
        // Step 2: calculate statistics
        double avg = calculateAverage(scores);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }
        }
        
        
        // Step 3: write and print report
        writeReport(scores, avg, highest, lowest, "report.txt");
        
    } 
 
    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        // your code here
        ArrayList<Integer> scores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;                       // skip blank lines
                }
                try {
                    scores.add(Integer.parseInt(line));
                } catch (NumberFormatException e) {
                    System.out.println("Warning: skipping invalid line: \"" + line + "\"");
                    invalidCount++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return scores;

    }
 
    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        // your code here
        if (scores.isEmpty()) {
        return 0.0;
        }

        double total = 0;
        for (int score : scores) {
            total += score;
        }
        return total / scores.size();
    } 
 
    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        // your code here
        if (scores.isEmpty()) {
            System.out.println("No valid scores found (" + invalidCount + " invalid lines skipped). Report not generated.");
            return;
        }

        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;
    for (int score : scores) {
        if (score >= 90) {
            countA++;
        } else if (score >= 80) {
            countB++;
        } else if (score >= 70) {
            countC++;
        } else if (score >= 60) {
            countD++;
        } else {
            countF++;
        }
    }

    
    ArrayList<String> lines = new ArrayList<>();
    lines.add("=== Grade Analysis Report ===");
    lines.add(String.format("%-24s%6d", "Total scores processed:", scores.size()));
    lines.add(String.format("%-24s%6d", "Invalid lines skipped:", invalidCount));
    lines.add("");
    lines.add(String.format("%-24s%6.2f", "Average score:", avg));
    lines.add(String.format("%-24s%6d", "Highest score:", high));
    lines.add(String.format("%-24s%6d", "Lowest score:", low));
    lines.add("");
    lines.add("Grade distribution:");
    lines.add(String.format("  %-16s%4d", "A (90-100):", countA));
    lines.add(String.format("  %-16s%4d", "B (80-89):", countB));
    lines.add(String.format("  %-16s%4d", "C (70-79):", countC));
    lines.add(String.format("  %-16s%4d", "D (60-69):", countD));
    lines.add(String.format("  %-16s%4d", "F (below 60):", countF));

    
    for (String line : lines) {
        System.out.println(line);
    }

    
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
        for (String line : lines) {
            writer.write(line);
            writer.newLine();
        }
        System.out.println("\nReport saved to " + outputFile);
    } catch (IOException e) {
        System.out.println("Error writing report: " + e.getMessage());
    }
    }
} 