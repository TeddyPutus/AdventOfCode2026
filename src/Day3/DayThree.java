package Day3;

import common.Solver;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

record Point(Integer x, Integer y){}

public class DayThree extends Solver {
    Path codeSource = Paths.get(DayThree.class.getResource("").toURI());
    String fileName = String.valueOf(codeSource.resolve("input.txt"));

    public DayThree() throws URISyntaxException {
    }


    private Stream<String> getFileContents(){
        try{
            return Files.lines(Paths.get(fileName));
        }catch(Exception e){
            return Stream.empty();
        }
    }

    public static <T> List<List<T>> getUniqueSetsOf4(List<T> input) {
        // Ensure all input items are unique while preserving order
        List<T> items = new ArrayList<>(new LinkedHashSet<>(input));
        List<List<T>> results = new ArrayList<>();
        int n = items.size();

        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                for (int k = j + 1; k < n - 1; k++) {
                    for (int l = k + 1; l < n; l++) {
                        results.add(Arrays.asList(
                                items.get(i), items.get(j), items.get(k), items.get(l)
                        ));
                    }
                }
            }
        }
        return results;
    }

    private Double getLength(Point p1, Point p2){
        return Math.pow(p1.x() - p2.x(), 2) + Math.pow(p1.y() - p2.y(), 2);
    }

    private Integer countAllSquares(List<String> lines){
        Integer gridYSize = lines.size();
        Integer gridXSize = lines.getFirst().length();
        List<Point> points = new ArrayList<>();
        AtomicReference<Integer> squareCount = new AtomicReference<>(0);

        for(int x =0; x<gridXSize; x++){
            for(int y =0; y<gridYSize; y++){
                if(lines.get(y).charAt(x)== '#'){
                    points.add(new Point(x, y));
                }
            }
        }

        List<List<Point>> results = getUniqueSetsOf4(points);

        results.forEach(result->{
           List<Double> vectors = new ArrayList<>(List.of(
                   getLength(result.get(0), result.get(1)),
                   getLength(result.get(0), result.get(2)),
                   getLength(result.get(0), result.get(3)),
                   getLength(result.get(1), result.get(2)),
                   getLength(result.get(1), result.get(3)),
                   getLength(result.get(2), result.get(3))
           ));
           vectors.sort(Double::compareTo);
           if(Collections.frequency(vectors, vectors.getFirst()) == 4 && Collections.frequency(vectors, vectors.getLast()) == 2){
               squareCount.getAndSet(squareCount.get() + 1);
           }
        });
        return squareCount.get();
    }

    private Integer countStraightSquares(List<String> lines, Integer row, Integer col){
        Integer gridYSize = lines.size();
        Integer gridXSize = lines.getFirst().length();
        Integer squareCount = 0;

        Integer vectorLength = 1;

        while(vectorLength + col < gridXSize && vectorLength + row < gridYSize){
            if(
                lines.get(row).charAt(col) == '#' &&
                lines.get(row).charAt(vectorLength + col) == '#' &&
                lines.get(vectorLength + row).charAt(col) == '#' &&
                lines.get(vectorLength + row).charAt(vectorLength + col) == '#'
            ) {
                System.out.println("square found");
                squareCount++;
            }
            vectorLength++;
        }

        return squareCount;
    }

    @Override
    public void solve() {
        List<String> stream = getFileContents().toList();
        Integer squareCounter = 0;

        Integer gridYSize = stream.size();
        Integer gridXSize = stream.getFirst().length();

        for(int row = 0; row < gridYSize; row++){
            for(int col = 0; col < gridXSize; col++){
                if(stream.get(row).charAt(col) == '#'){
                    // check straight
                    // check diag?
                    System.out.println("# at " + row + " " + col);
                    squareCounter+=countStraightSquares(stream, row, col);

                }
            }
        }

//        System.out.println("Part one: " + squareCounter);

        System.out.println("Part two: " + countAllSquares(stream));
    }

    @Override
    public String getName() {
        return "Day three";
    }
}
