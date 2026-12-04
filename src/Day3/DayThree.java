package Day3;

import common.Solver;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

record Point(Integer x, Integer y){}

public class DayThree extends Solver {
    Path codeSource = Paths.get(DayThree.class.getResource("").toURI());
    String fileName = String.valueOf(codeSource.resolve("input.txt"));
    List<List<Point>> foundSquares = new ArrayList<>();

    public DayThree() throws URISyntaxException {
    }


    private Stream<String> getFileContents(){
        try{
            return Files.lines(Paths.get(fileName));
        }catch(Exception e){
            return Stream.empty();
        }
    }

    private Boolean squareAlreadyExists(List<Point> square){
        return this.foundSquares.stream().anyMatch(
                sq -> {
                    return sq.stream().allMatch(
                            point -> {
                                return square.stream().anyMatch( pt -> pt.x().equals(point.x()) && pt.y().equals(point.y()));
                            }
                    );
                }
        );
    }


    private Integer getSquaresFromVectors(List<Point> input, List<String> lines){
        List<Point> items = new ArrayList<>(new LinkedHashSet<>(input));
        int n = items.size();
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                Point p1 = items.get(i);
                Point p2 = items.get(j);

                Integer dx = p2.x() - p1.x();
                Integer dy = p2.y() - p1.y();

                // two possible squares
                Point p3a = new Point(p1.x() - dy, p1.y() + dx);
                Point p4a = new Point(p2.x() - dy, p2.y() + dx);

                Point p3b = new Point(p1.x() + dy, p1.y() - dx);
                Point p4b = new Point(p2.x() + dy, p2.y() - dx);

                Boolean squareOneExists = List.of(p1, p2, p3a, p4a).stream().allMatch(p -> {
                    try {
                        return lines.get(p.y()).charAt(p.x()) == '#';
                    }catch (Exception e){
                        return false;
                    }
                });

                Boolean squareTwoExists = List.of(p1, p2, p3b, p4b).stream().allMatch(p -> {
                    try {
                        return lines.get(p.y()).charAt(p.x()) == '#';
                    }catch (Exception e){
                        return false;
                    }
                });

                if(squareOneExists && !squareAlreadyExists(List.of(p1, p2, p3a, p4a))) this.foundSquares.add(List.of(p1, p2, p3a, p4a));
                if(squareTwoExists && !squareAlreadyExists( List.of(p1, p2, p3b, p4b))) this.foundSquares.add(List.of(p1, p2, p3b, p4b));
            }
        };
        return this.foundSquares.size();
    }

    private Integer countAllSquares(List<String> lines){
        Integer gridYSize = lines.size();
        Integer gridXSize = lines.getFirst().length();
        List<Point> points = new ArrayList<>();

        for(int x =0; x<gridXSize; x++){
            for(int y =0; y<gridYSize; y++){
                if(lines.get(y).charAt(x)== '#'){
                    points.add(new Point(x, y));
                }
            }
        }

        return getSquaresFromVectors(points, lines);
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
                    squareCounter+=countStraightSquares(stream, row, col);

                }
            }
        }

        System.out.println("Part one: " + squareCounter);

        System.out.println("Part two: " + countAllSquares(stream));
    }

    @Override
    public String getName() {
        return "Day three";
    }
}
