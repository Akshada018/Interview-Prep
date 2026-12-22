package arrays;

public class CountEvenOddNumbers {
    public static void main(String[] args) {
        int[] arr = {10, 15, 22, 33, 40, 51, 60};

        findEvenOdd(arr);
    }

    public static void findEvenOdd(int[] arr){
        int evenNumbers = 0;
        int oddNumbers = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                evenNumbers++;
            }else{
                oddNumbers++;
            }
        }

        System.out.println("Even Numbers: "+ evenNumbers);
        System.out.println("Odd Numbers: "+ oddNumbers);

    }
}
