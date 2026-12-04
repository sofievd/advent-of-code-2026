package day3;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.List;

public class Part1 {
    public static void main(String[] args) throws FileNotFoundException {
        //List<String> inputList = FileUtil.readFile("src/main/resources/day3/testSample3.txt");
        List<String> inputList = FileUtil.readFile("src/main/resources/day3/sample.txt");

        inputList.forEach(s -> System.out.println(s));

        char[][] forest = new char[inputList.size()][inputList.getFirst().length()];

        for (int row = 0; row < inputList.size(); row++) {
            for (int col = 0; col < inputList.get(row).length(); col++) {
                forest[row][col] = inputList.get(row).charAt(col);
            }
        }

        int count = 0;


        for (int row = 0; row < forest.length; row++) {
            for (int col = 0; col < forest[row].length; col++) {
                count += countSquaresFromCorner(forest, row, col);

            }
        }

        System.out.println(count);
    }

    private static int countSquaresFromCorner(char[][] forest, int topLeftRow, int topLeftCol) {
        if (forest[topLeftRow][topLeftCol] != '#') {
            return 0;
        }

        int count = 0;
        // #.#.#
        // .....
        // #.#.#
        // .....
        // #.#.#

        // corner 1 is found

        for (int topRightCol = topLeftCol + 1; topRightCol < forest.length; topRightCol++) {
            int distance = topRightCol - topLeftCol;
            if (forest[topLeftRow][topRightCol] != '#') {
                continue;
            }

            int bottomRow = topLeftRow + distance;
            if (bottomRow >= forest.length) {
                continue;
            }

            // corner 2 is found
            if (forest[(bottomRow)][topRightCol] != '#') {
                continue;
            }
            // corner 3 is found
            if (forest[bottomRow][topLeftCol] != '#') {
                continue;
            }

            count++;
            System.out.println("square at: " + topLeftRow + "," + topLeftCol + "; " + topLeftRow + "," + topRightCol + "; " + bottomRow + "," + topRightCol + "; " + bottomRow + "," + topLeftCol);

        }

        return count;

    }

}
