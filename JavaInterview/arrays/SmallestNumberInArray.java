package arrays;

public class SmallestNumberInArray {
    public static void main(String[]args) {
        int[] arr = {45, 12, 78, 5, 23, 9};
        smallestElement(arr);

    }

    public static void smallestElement(int[] arr){
        int smallest = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] < smallest){
                smallest = arr[i];
            }
        }
        System.out.println(smallest);
    }
}
