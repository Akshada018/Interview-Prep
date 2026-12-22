package arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class SecondLargestDistinctNumber {
    public static void main(String[] args){
        int[] arr = {10, 50, 30, 50, 20};
//        secondLargestDistNumber(arr);
        secondLargestNumber(arr);
    }

    public static void secondLargestDistNumber(int[] arr){
        HashSet<Integer> hs = new HashSet<>();
        for(int i = 0; i<arr.length; i++){
            hs.add(arr[i]);
        }

        List<Integer> list = new ArrayList<>(hs);
        Collections.sort(list);
//        System.out.println(list);
        if(list.size() < 2){
            System.out.println("Second largest number does not exist");
            return;
        }
        System.out.println(list.get(list.size() - 2));
    }

    public static void secondLargestNumber(int[] arr){
       int largest = Integer.MIN_VALUE;
       int secondLargest = Integer.MIN_VALUE;

       for(int i = 0; i<arr.length; i++){
           if(arr[i] > largest){
               secondLargest = largest;
               largest = arr[i];
           } else if(arr[i] > secondLargest && arr[i] != largest){
               secondLargest = arr[i];
           }
       }

        System.out.println("SecondLargest : "+secondLargest);
    }
}