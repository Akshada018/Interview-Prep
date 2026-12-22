package arrays;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeating {
    public static void main(String[] args){
//        int[] arr = {4, 3, 5, 1, 2, 1, 4, 5};
        int[] arr = {4, 4, 5, 5, 6, 6};
        boolean isFound = false;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0 )+ 1);

        }
        for(int i = 0; i < arr.length; i++){
            if(map.get(arr[i]) == 1){
                System.out.println(arr[i]);
                isFound = true;
                break;
            }
        }
        if(!isFound){
            System.out.println("No non-repeating element available ");
        }

//        for(Map.Entry<Integer, Integer> mp : map.entrySet()){
//            if(mp.getValue() == 1){
//                System.out.println(mp.getKey());
//                break;
//            }
//        }


    }
}
