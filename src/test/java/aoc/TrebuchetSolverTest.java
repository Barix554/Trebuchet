package aoc;

import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TrebuchetSolverTest {

    @Test
    void testBigInputFile() throws Exception {
        List<String> lines = Files.readAllLines(Paths.get("input.txt"));

        TrebuchetSolver solver = new TrebuchetSolver();
        int result = solver.sumCalibrationValues(lines);

        assertEquals(54605, result);
    }
}
