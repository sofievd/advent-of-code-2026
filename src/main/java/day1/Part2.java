package day1;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Part2 {
    public static void main(String[] args) throws FileNotFoundException {

        List<String> input = FileUtil.readFile("src/main/resources/day1/sample.txt");
        Map<String, Integer> idRepetitionMap = new HashMap<>();

        input.forEach(l -> idRepetitionMap.put(l, idRepetitionMap.getOrDefault(l, 0) + 1));

        List<String> sortedList = idRepetitionMap.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue())
                .map(Map.Entry::getKey)
                .toList();

        //sortedList.forEach(System.out::println);
        int result = 1;
        for (int i = 0; i < 3; i++) {
            //int temp = Integer.parseInt(sortedList.get(i));

            result *= Integer.parseInt(sortedList.get(i));
        }

        System.out.println(result);

    }
}
