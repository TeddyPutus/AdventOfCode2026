package day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

class Waypoint{
    private Waypoint next;
    private final Character name;

    public Waypoint(Character name){
        this.name = name;
    }

    public void setNext(Waypoint next){
        this.next = next;
    }

    public Boolean isMatch(Character character){
        System.out.println("Checking " + name + " ->  " + character);
        return name.equals(character);
    }

    public Waypoint getNext() {
        return next;
    }
}



public class Solver {
    private final Waypoint startPoint;
    private Waypoint currentPoint;
    // path is ALWAYS a repeating pattern of ROYGBV
    // input is list of next waypoint to go to.
    String fileName = "C:\\Users\\teddy\\Documents\\GitHub\\AdventOfCode2026\\src\\day2\\input.txt" ;
    Stream<String> directions = Files.lines(Paths.get(fileName));


    public Solver() throws IOException {
        this.startPoint = new Waypoint('r');
        this.currentPoint = this.startPoint;

        Waypoint o = new Waypoint('o');
        Waypoint y = new Waypoint('y');
        Waypoint g = new Waypoint('g');
        Waypoint b = new Waypoint('b');
        Waypoint v = new Waypoint('v');

        startPoint.setNext(o);
        o.setNext(y);
        y.setNext(g);
        g.setNext(b);
        b.setNext(v);
        v.setNext(startPoint);
    }

    public void solve(){
        AtomicReference<Integer> stepsTaken = new AtomicReference<>(0);
        directions.forEach(d -> {

        for (Character direction: d.toCharArray()){
            System.out.println("Direction is: " + direction);
            //always take at least one step
            stepsTaken.getAndSet(stepsTaken.get() + 1);
            this.currentPoint = this.currentPoint.getNext();


            while(!this.currentPoint.isMatch(direction)){
                stepsTaken.getAndSet(stepsTaken.get() + 1);
                this.currentPoint = this.currentPoint.getNext();
            }
            System.out.println("Steps taken: " + stepsTaken.get());
        }
        });

    }

    public static void sortCustom(char[] chars, String customOrder) {
        int[] count = new int[256];
        for (char c : chars) {
            count[c]++;
        }

        int index = 0;
        for (char c : customOrder.toCharArray()) {
            while (count[c] > 0) {
                chars[index++] = c;
                count[c]--;
            }
        }
    }

    public void solvePartTwo() throws IOException {
        this.currentPoint = this.startPoint;

        char[] directions = Files.readString(Paths.get(fileName))
                .replaceAll("\\s+", "")
                .toCharArray();

        sortCustom(directions, "rvbgyo");

        System.out.println(directions);

        AtomicReference<Integer> stepsTaken = new AtomicReference<>(0);

        for (Character direction: directions){
            System.out.println("Direction is: " + direction);
            //always take at least one step
            stepsTaken.getAndSet(stepsTaken.get() + 1);
            this.currentPoint = this.currentPoint.getNext();


            while(!this.currentPoint.isMatch(direction)){
                stepsTaken.getAndSet(stepsTaken.get() + 1);
                this.currentPoint = this.currentPoint.getNext();
            }
            System.out.println("Steps taken: " + stepsTaken.get());
        }
    }
}
