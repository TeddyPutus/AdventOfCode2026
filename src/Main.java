import DayThree.DayThree;
import common.Solver;
import day1.DayOne;
import day2.DayTwo;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;

void main() throws IOException, URISyntaxException {
    List<Solver> solvers = Arrays.asList(
            new DayOne(),
            new DayTwo(),
            new DayThree()
    );

    for (Solver solver : solvers) {
        System.out.println(solver.getName());
        solver.solve();
    }
}