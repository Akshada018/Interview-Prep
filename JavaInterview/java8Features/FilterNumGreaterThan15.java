package java8Features;

import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class FilterNumGreaterThan15 {
    public static void main(String[]args){
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25, 30);

        List<Integer> processedNumbers = numbers.stream()
                .filter(n -> n > 15)
                .map(n -> n*2)
                .collect(Collectors.toList());

        System.out.println(processedNumbers);
    }
}
