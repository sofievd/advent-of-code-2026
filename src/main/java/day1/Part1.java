package day1;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.*;
import java.util.stream.Collectors;

public class Part1 {
    public static void main(String[] args) throws FileNotFoundException {
        //TODO try catch
        List<String> input =  FileUtil.readFile("src/main/resources/day1/sample.txt");
        Map<String, Integer> idRepetitionMap = new HashMap<>();

        input.forEach(l -> idRepetitionMap.put(l, idRepetitionMap.getOrDefault(l,0)+1));

        List<String> sortedList = idRepetitionMap.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .toList();

        // sortedList.forEach(System.out::println);
        int result = 1;
        for (int i = 0; i < 3; i++) {
            //int temp = Integer.parseInt(sortedList.get(i));

            result *= Integer.parseInt(sortedList.get(i));
        }

        System.out.println(result);

    }

    public static <K, V extends Comparable<? super V>> Map<K, V> sortMapByValueDescending(Map<K, V> map) {
        return map.entrySet()
                .stream()
                .sorted(Map.Entry.<K, V>comparingByValue().reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
    }
}

