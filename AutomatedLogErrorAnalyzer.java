import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public class AutomatedLogErrorAnalyzer {

    private static final String DEFAULT_LOG_FILE = "server-log.txt";

    public static void main(String[] args) {
        String logFilePath = args.length > 0 ? args[0] : DEFAULT_LOG_FILE;

        Map<String, Integer> errorCounts = new LinkedHashMap<>();
        int totalErrors = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(logFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("[ERROR]")) {
                    totalErrors++;

                    String category = extractErrorCategory(line);
                    errorCounts.put(category, errorCounts.getOrDefault(category, 0) + 1);
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to read log file: " + logFilePath);
            System.out.println("Reason: " + e.getMessage());
            return;
        }

        printSummary(totalErrors, errorCounts);
    }

    private static String extractErrorCategory(String line) {
        int errorIndex = line.indexOf("[ERROR]");
        if (errorIndex == -1) {
            return "Unknown Error";
        }

        int messageStart = errorIndex + "[ERROR]".length();
        if (messageStart >= line.length()) {
            return "Unknown Error";
        }

        String message = line.substring(messageStart).trim();

        int whileIndex = message.indexOf(" while");
        int forIndex = message.indexOf(" for");

        int cutIndex = -1;
        if (whileIndex != -1 && forIndex != -1) {
            cutIndex = Math.min(whileIndex, forIndex);
        } else if (whileIndex != -1) {
            cutIndex = whileIndex;
        } else if (forIndex != -1) {
            cutIndex = forIndex;
        }

        if (cutIndex != -1) {
            message = message.substring(0, cutIndex).trim();
        }

        if (message.isEmpty()) {
            return "Unknown Error";
        }

        return message;
    }

    private static void printSummary(int totalErrors, Map<String, Integer> errorCounts) {
        if (totalErrors == 0) {
            System.out.println("Found 0 errors.");
            return;
        }

        StringBuilder builder = new StringBuilder();
        builder.append("Found ")
               .append(totalErrors)
               .append(totalErrors == 1 ? " Error. " : " Errors. ");

        boolean first = true;
        for (Map.Entry<String, Integer> entry : errorCounts.entrySet()) {
            if (!first) {
                builder.append(", ");
            }
            first = false;

            int count = entry.getValue();
            String category = entry.getKey();

            builder.append(count).append(" ").append(pluralize(category, count));
        }

        System.out.println(builder.toString());
    }

    private static String pluralize(String category, int count) {
        if (count == 1) {
            return category;
        }
        if (category.endsWith("s")) {
            return category;
        }
        return category + "s";
    }
}

