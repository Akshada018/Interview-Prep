package arrays;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfElements {
    public static void main(String[] args){
        int[] arr = {1, 2, 2, 3, 1, 1, 4};
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }

        for (Map.Entry<Integer, Integer> mp :map.entrySet()){
            System.out.println(mp.getKey() + " : "+ mp.getValue());
        }
    }

}
