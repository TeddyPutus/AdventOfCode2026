package day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

enum order{
    MAX,
    MIN
}

public class Solver {
    String fileName = "C:\\Users\\teddy\\Documents\\GitHub\\AdventOfCode2026\\src\\day1\\input.txt" ;
    Stream<String> stream = Files.lines(Paths.get(fileName));

    public Solver() throws IOException {
    }


    private List<Integer> getN(List<Integer> list, Integer n, order minMax){
        return list.stream().collect(Collectors.groupingBy(i -> i, Collectors.counting()))
                .entrySet().stream()
                .sorted(minMax == order.MIN? Map.Entry.comparingByValue() : Collections.reverseOrder(Map.Entry.comparingByValue()))
                .map(Map.Entry::getKey)
                .limit(n)
                .collect(Collectors.toList());
    }


    public void solve(){
        List<Integer> solutionList = new ArrayList<>();
        stream.forEachOrdered(el -> solutionList.add(Integer.parseInt(el)));

        System.out.println(
                STR."Part one: \{getN(solutionList, 3, order.MAX).stream().reduce(1, (x, y) -> x * y)}"
        );

        System.out.println(
                STR."Part two: \{getN(solutionList, 3, order.MIN).stream().reduce(1, (x, y) -> x * y)}"
        );
    }

}
