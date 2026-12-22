package arrays;

import java.util.Arrays;

public class MaxElement {
    public static void main(String[] args){
    int[] arr = {12, 45, 7, 89, 23, 56};
        int max = solutionByBruteForce(arr);
//        System.out.println(max);

        int max1 = solutionBySorting(arr);
        System.out.println(max1);
    }

    public static int solutionByBruteForce(int[] arr){
        int max = arr[0];
        for(int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
//            System.out.println(max);
    }

    public static int solutionBySorting(int[] arr){
        Arrays.sort(arr);
        return arr[arr.length - 1];
    }
}
