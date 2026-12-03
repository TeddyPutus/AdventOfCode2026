package DayThree;

import common.Solver;
import day2.DayTwo;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

class Quadrilateral{
    private final Point p1;
    private final Point p2;
    private final Point p3;
    private final Point p4;

    public Quadrilateral(Point p1, Point p2, Point p3, Point p4){
        // sort points by left to right, top to bottom

        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.p4 = p4;
    }

    public Boolean isSquare(){
        return Objects.equals(p1.x, p2.x)
                && Objects.equals(p3.x, p4.x)
                && Objects.equals(p1.y, p3.y)
                & Objects.equals(p2.y, p4.y);
    }
}

class Point{
    public Integer x;
    public Integer y;
    public Point(Integer x, Integer y){}
}

class Graph{
    private ArrayList<Point> points;
    public Graph(){
        points = new ArrayList<>();
    }

    public void addPoint(Point p){
        points.add(p);
    }
}

public class DayThree extends Solver {
    Path codeSource = Paths.get(DayThree.class.getResource("").toURI());
    String fileName = String.valueOf(codeSource.resolve("example.txt"));
    Graph graph =  new Graph();

    public DayThree() throws URISyntaxException {
    }


    private Stream<String> getFileContents(){
        try{
            return Files.lines(Paths.get(fileName));
        }catch(Exception e){
            return Stream.empty();
        }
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

        System.out.println("Part one: " + squareCounter);
    }

    @Override
    public String getName() {
        return "Day three";
    }
}
