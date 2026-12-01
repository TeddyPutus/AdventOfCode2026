package day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class Solver {
    String fileName = "C:\\Users\\teddy\\Documents\\GitHub\\AdventOfCode2026\\src\\day1\\input.txt" ;
    Stream<String> stream = Files.lines(Paths.get(fileName));

    public Solver() throws IOException {
    }

    private Integer getAndDeleteMaxValue(Map<String, Integer> map) {
        String value = Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
        map.remove(value);
        return Integer.parseInt(value);

    }

    private Integer getAndDeleteMinValue(Map<String, Integer> map) {
        String value = Collections.min(map.entrySet(), Map.Entry.comparingByValue()).getKey();
        map.remove(value);
        return Integer.parseInt(value);

    }

    public void solve(){
        Map<String,Integer> solutionMap = new HashMap<>();

        stream.forEach(
                line -> {
                    line = line.strip();
                    if(line.isEmpty()){
                        return;
                    }
                    if(solutionMap.containsKey(line)){
                        solutionMap.put(line,solutionMap.get(line)+1);
                    }else{
                        solutionMap.put(line,1);
                    }
                }
        );

        Integer solution = getAndDeleteMaxValue(solutionMap) * getAndDeleteMaxValue(solutionMap) * getAndDeleteMaxValue(solutionMap);
        System.out.println(solution);

        solution = getAndDeleteMinValue(solutionMap) * getAndDeleteMinValue(solutionMap) * getAndDeleteMinValue(solutionMap);
        System.out.println(solution);
    }

}
