package aoc;

import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            CalibrationReader reader = new CalibrationReader();
            TrebuchetSolver solver = new TrebuchetSolver();
            Path inputPath = Path.of("input.txt");

            List<String> lines = reader.readLines(inputPath);

            int result = solver.sumCalibrationValues(lines);

            System.out.println("Suma wartości kalibracyjnych: " + result);

        } catch (Exception e) {
            System.err.println("Błąd podczas przetwarzania pliku: " + e.getMessage());
        }
    }
}
