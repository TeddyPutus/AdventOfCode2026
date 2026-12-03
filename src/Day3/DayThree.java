package Day3;

import common.Solver;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

public class DayThree extends Solver {
    Path codeSource = Paths.get(DayThree.class.getResource("").toURI());
    String fileName = String.valueOf(codeSource.resolve("example.txt"));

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

    record Point(Integer x, Integer y){}

    private List<Point> rotateNinety(List<Point> points){
        /*
        * point 1 is the pivot corner sop no calculation needed for it
        * pivot corner is (cx, cy)
        * For each corner shift to origin, rotate, then shift back
        * shift to origin (dx, dy) = (x - cx, y - cy)
        * rotate (for proper angles you'd use sine or cosine to figure it out, for 90 degrees it's simple
        * rotate 90: (dx, dy) -> (-dy, dx)
        * Shift back (so and (cx, cy) again
        * */

        Point p1 = points.get(0);
        Point p2 = points.get(1);
        Point p3 = points.get(2);
        Point p4 = points.get(3);

        return List.of(
                p1,
                new Point((p2.y - p1.y) + p1.x, -(p2.x- p1.x) + p1.y),
                new Point((p3.y - p1.y) + p1.x, -(p3.x- p1.x) + p1.y),
                new Point((p4.y - p1.y) + p1.x, -(p4.x- p1.x) + p1.y)
        );
    }

    private Map<String, List<Point>> rotatePointsAroundCorner(Point p1, Point p2, Point p3, Point p4){
        Map<String, List<Point>> points = new HashMap<>();
        points.put("0", List.of(p1, p2, p3, p4));
        points.put("90", rotateNinety(points.get("0")));
        points.put("180", rotateNinety(points.get("90")));
        points.put("270", rotateNinety(points.get("180")));
        return points;
    }

    private Integer countRotatedSquares(List<String> lines, Integer row, Integer col){
        Integer gridYSize = lines.size();
        Integer gridXSize = lines.getFirst().length();
        AtomicReference<Integer> squareCount = new AtomicReference<>(0);

        List<List<Point>> foundSquares = new ArrayList<>();

        Integer vectorLength = 1;

        while(vectorLength + col < gridXSize && vectorLength + row < gridYSize){
            Map<String, List<Point>> squares = this.rotatePointsAroundCorner(
                    new Point(row, col),
                    new Point(row + vectorLength, col),
                    new Point(row, col + vectorLength),
                    new Point(row + vectorLength, col + vectorLength)
            );

            squares.values().forEach(square -> {
                try{
                    if(
                        lines.get(square.get(0).y).charAt(square.get(0).x) == '#' &&
                        lines.get(square.get(1).y).charAt(square.get(1).x) == '#' &&
                        lines.get(square.get(2).y).charAt(square.get(2).x) == '#' &&
                        lines.get(square.get(3).y).charAt(square.get(3).x) == '#'
                    ) {
                        System.out.println("square found");
                        squareCount.getAndSet(squareCount.get() + 1);
                        foundSquares.add(square);
                    }
                }catch(Exception e){
                    System.out.println("Invalid square: " + e.getMessage());
                }
            });
            vectorLength++;
        }

        return squareCount.get();
    }

    @Override
    public void solve() {
        List<String> stream = getFileContents().toList();
        Integer partOneCounter = 0;
        Integer partTwoCounter = 0;

        Integer gridYSize = stream.size();
        Integer gridXSize = stream.getFirst().length();

        for(int row = 0; row < gridYSize; row++){
            for(int col = 0; col < gridXSize; col++){
                if(stream.get(row).charAt(col) == '#'){
                    // check straight
                    // check diag?
                    System.out.println("# at " + row + " " + col);
                    partOneCounter+=countStraightSquares(stream, row, col);
                    partTwoCounter+=countRotatedSquares(stream, row, col);

                }
            }
        }

//        System.out.println("Part one: " + partOneCounter);
        System.out.println("Part two: " + partTwoCounter);
    }

    @Override
    public String getName() {
        return "Day three";
    }
}
