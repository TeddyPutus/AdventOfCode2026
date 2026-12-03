package DayThree;

import common.Solver;
import day2.DayTwo;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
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
    String fileName = String.valueOf(codeSource.resolve("input.txt"));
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


    @Override
    public void solve() {
        Stream<String> stream = getFileContents();
        AtomicInteger rowCounter = new AtomicInteger(0);

        stream.map(String::toCharArray).forEachOrdered(chars -> {
            int row = rowCounter.getAndIncrement();
            for (int col = 0; col < chars.length; col++) {
                char ch = chars[col];

                if(ch == '#'){
                    graph.addPoint(new Point(col, row));
                }
            }
        });
    }

    @Override
    public String getName() {
        return "Day three";
    }
}
