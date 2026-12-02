package day2;

import common.Solver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;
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
        return name.equals(character);
    }

    public Waypoint getNext() {
        return next;
    }
}



public class DayTwo extends Solver {
    private final Waypoint startPoint;
    private Waypoint currentPoint;
    String name = "Day two";
    String fileName = "C:\\Users\\teddy\\Documents\\GitHub\\AdventOfCode2026\\src\\day2\\input.txt" ;
    Stream<String> directions = Files.lines(Paths.get(fileName));


    public DayTwo() throws IOException {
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

    public String getName() {
        return "Day two";
    }

    public void solve() {
        AtomicReference<Integer> stepsTaken = new AtomicReference<>(0);

        partOne(stepsTaken);

        partTwo(stepsTaken);

    }

    private void partTwo(AtomicReference<Integer> stepsTaken) {
        stepsTaken.set(0);
        this.currentPoint = this.startPoint;

        try{
            char[] directions = Files.readString(Paths.get(fileName))
                    .replaceAll("\\s+", "")
                    .toCharArray();
            directions = sortCustom(directions, "rvbgyo");

            calculateStepsTaken(directions, stepsTaken);

            System.out.println("Part two: " + stepsTaken.get());
        }catch(Exception e){
            return;
        }
    }

    private void partOne(AtomicReference<Integer> stepsTaken) {
        directions.forEach(d -> {
            calculateStepsTaken(d.toCharArray(), stepsTaken);
        });
        System.out.println("Part one: " + stepsTaken.get());
    }

    private void calculateStepsTaken(char[] d, AtomicReference<Integer> stepsTaken) {
        for (Character direction : d) {
            //always take at least one step
            stepsTaken.getAndSet(stepsTaken.get() + 1);
            this.currentPoint = this.currentPoint.getNext();


            while (!this.currentPoint.isMatch(direction)) {
                stepsTaken.getAndSet(stepsTaken.get() + 1);
                this.currentPoint = this.currentPoint.getNext();
            }
        }
    }

    public static char[] sortCustom(char[] chars, String customOrder) {
        ArrayList<Character> charList = new ArrayList<Character>();
        for (char c : customOrder.toCharArray()) {
            IntStream.range(0, chars.length).filter(i -> chars[i] == c).forEachOrdered(n -> {
                charList.add(c);
            });
        }

        return charList.stream()
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                .toString()
                .toCharArray();
    }
}
