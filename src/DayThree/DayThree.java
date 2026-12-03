package DayThree;

import common.Solver;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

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
