package java8Features;

import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.Map;

public class DuplicateNumbersByStream {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 40, 50);

    List<Integer> num= numbers.stream().
               collect(Collectors.groupingBy(a -> a, Collectors.counting()))
            .entrySet().stream()
            .filter(a -> a.getValue() > 1)
            .map(a -> a.getKey())
            .collect(Collectors.toList());

        System.out.println(num);

    }
}
