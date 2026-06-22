import java.util.*;

public class CSVAnalyzer {
    public static String[][] parseCSV(String input) {
        String[] rows = input.split("\n");
        String[][] data = new String[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            data[i] = rows[i].split(",");
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = data[i][j].trim();
            }
        }
        return data;
    }

    public static void analyzeData(String[][] data) {
        int cols = data[0].length;
        System.out.println("\nColumn Stats:");
        for (int c = 0; c < cols; c++) {
            boolean numeric = true;
            double sum = 0;
            int count = 0;
            Set<String> unique = new HashSet<>();
            for (int r = 1; r < data.length; r++) {
                String val = data[r][c];
                try {
                    double d = Double.parseDouble(val);
                    sum += d;
                    count++;
                } catch (Exception e) {
                    numeric = false;
                }
                unique.add(val);
            }
            System.out.print("Column " + data[0][c] + " -> ");
            if (numeric && count > 0) {
                System.out.println("Average = " + (sum / count));
            } else {
                System.out.println("Unique values = " + unique.size());
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter CSV-like data:");
        String input = "";
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) break;
            input += line + "\n";
        }
        String[][] data = parseCSV(input);
        analyzeData(data);
        sc.close();
    }
}
