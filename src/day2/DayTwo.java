package day2;

import common.Solver;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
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
    Path codeSource = Paths.get(DayTwo.class.getResource("").toURI());
    String fileName = String.valueOf(codeSource.resolve("input.txt"));

    public DayTwo() throws IOException, URISyntaxException {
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
        partOne();
        partTwo();
    }

    private char[] getCharArray() {
        try{
            return Files.readString(Paths.get(fileName))
                    .replaceAll("\\s+", "")
                    .toCharArray();
        }
        catch(Exception e){
                return new char[0];
        }
    }

    private void partTwo() {
        this.currentPoint = this.startPoint;
        System.out.println("Part two: " + calculateStepsTaken(sortCustom(getCharArray(), "rvbgyo")));
    }

    private void partOne() {
        System.out.println("Part one: " + calculateStepsTaken(getCharArray()));
    }

    private Integer calculateStepsTaken(char[] d) {
        AtomicReference<Integer> stepsTaken = new AtomicReference<>(0);
        for (Character direction : d) {
            do {
                stepsTaken.getAndSet(stepsTaken.get() + 1);
                this.currentPoint = this.currentPoint.getNext();
            } while (!this.currentPoint.isMatch(direction));
        }
        return stepsTaken.get();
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
