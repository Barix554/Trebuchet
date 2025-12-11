package aoc;

public class TrebuchetSolver {
    public int getCalibrationValue(String line) {
        Character first = null;
        Character last = null;

        for (char ch : line.toCharArray()) {
            if (Character.isDigit(ch)) {
                if (first == null) first = ch;
                last = ch;
            }
        }

        if (first == null || last == null) {
            throw new IllegalArgumentException("Line does not contain digits: " + line);
        }

        return Integer.parseInt("" + first + last);
    }

    public int sumCalibrationValues(Iterable<String> lines) {
        int sum = 0;
        for (String line : lines) {
            sum += getCalibrationValue(line);
        }
        return sum;
    }
}
