import common.Solver;
import day1.DayOne;
import day2.DayTwo;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

void main() throws IOException {
    List<Solver> solvers = Arrays.asList(
            new DayOne(),
            new DayTwo()
    );

    for (Solver solver : solvers) {
        System.out.println(solver.getName());
        solver.solve();
    }
}