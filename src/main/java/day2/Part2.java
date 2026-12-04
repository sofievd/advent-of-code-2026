package day2;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Part2 {
    public static void main(String[] args) throws FileNotFoundException {
        String input = FileUtil.readFileToString("src/main/resources/day2/sample.txt");
        String workOrder = "roygbv";

        int totalDistance = 0;
        HashMap<String, Integer> occurrenceMap = calculateOccurrence(input);
//        for (Map.Entry<String, Integer> entry : occurrenceMap.entrySet()) {
//            System.out.println(entry);
//        }


        ArrayList<String> colorOrder = new ArrayList<>();

        for (int i = 0; i < workOrder.length(); i++) {
            String color = findColorWithLargersDistance(input);
            // System.out.println(color);
            colorOrder.add(color);
            input = input.replaceAll(color, "");
        }

//        for (String s : colorOrder) {
//            System.out.println(s);
//        }

        totalDistance = calculateDistance(occurrenceMap, colorOrder);

        System.out.println(totalDistance);

    }

    static HashMap<String, Integer> calculateOccurrence(String input) {
        HashMap<String, Integer> recurrencyMap = new HashMap<>();
        for (char c : input.toCharArray()) {
            String character = String.valueOf(c);
            recurrencyMap.put(character, recurrencyMap.getOrDefault(character, 0) + 1);
        }
        return recurrencyMap;
    }

    static String findColorWithLargersDistance(String input) {
        String workOrder = "roygbv";
        int longestDistance = 0;
        String longestDistanceColor = "";
        for (char c : input.toCharArray()) {
            int distance = workOrder.indexOf(c);
            distance = checkDistance(distance);
            //System.out.println("distance: "+ distance +"letter: "+ c);
            if (longestDistance < distance) {

                longestDistance = distance;
                longestDistanceColor = String.valueOf(c);
            }
        }
        return longestDistanceColor;
    }

    static int checkDistance(int distance) {
        if (distance == 0) {
            distance = 6;
        }
        if (distance < 0) {
            distance = 6 + distance;
        }
        return distance;
    }

    static int calculateDistance(Map<String, Integer> colorMap, List<String> colorOder) {
        String workOrder = "roygbv";
        int totalDistance = 0;
        for (int i = 0; i< colorOder.size(); i ++) {
            String s = colorOder.get(i);
            if (s.isBlank()) {
                totalDistance += 0;
            } else {
               // System.out.println(s);
                int distance;
                if (i == 0) {
                    distance = workOrder.indexOf(colorOder.get(i));
                } else {
                    distance = workOrder.indexOf(colorOder.get(i)) - workOrder.indexOf(colorOder.get(i - 1));
                }
                distance = updateDistance(checkDistance(distance), colorMap.get(s));

                totalDistance += distance;
            }
        }
        return totalDistance;
    }

    static int updateDistance(int distance, int amount){
        int maxDistance = 6;
        return distance + maxDistance * (amount - 1);
    }

}
