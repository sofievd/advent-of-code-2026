package day2;

import util.FileUtil;

import java.io.FileNotFoundException;

public class Part1 {
    public static void main(String[] args) throws FileNotFoundException {
        String input = FileUtil.readFileToString("src/main/resources/day2/sample.txt");
        String workOrder = "roygbv";
        int totalDistance = 0;

        for (int i = 0; i < input.length(); i++) {
            int distance;
            if (i == 0) {
                distance = workOrder.indexOf(input.charAt(i));
            } else {
                distance = workOrder.indexOf(input.charAt(i)) - workOrder.indexOf(input.charAt(i - 1));
            }

            distance = calculateDistance(distance);
            totalDistance += distance;

        }

        System.out.println("total distance: " + totalDistance);
    }

    static int calculateDistance(int distance) {
        if (distance == 0) {
            distance = 6;
        }
        if (distance < 0) {
            distance = 6 + distance;
        }
        return distance;
    }

}
