import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findPairs(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        // foreach loop to add all the num values into the map
        for (int num : nums){
       //We're not simply assigning a value of 1 to each key.
        // We're counting how many times each number appears in the array
        if (map.containsKey(num)){
            // map[num]++;
            map.put(num, map.get(num) + 1);
            }
        else{
            // map[num] = 1;
            map.put(num, 1); 
            }
        }
        // iterating through the individual keys
        for (int n : map.keySet()){
            // this handles the case where k is 0,
            // meaning we are looking for duplicates of the same number
            // (1,1) and (2,2) are valid pairs, but (1,2) is not

            if(k == 0){
                if(map.get(n) > 1){
                    count++;
                }
            }
            else if (map.containsKey(n + k)){
                count++;
            }
        }

        return count;
        
    }
}