import java.util.Arrays;
import java.util.HashMap;

class Solution167 {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < numbers.length; i++){
            int n = target - numbers[i];
            if (map.containsKey(n)){
                return new int[]{map.get(n) + 1, i + 1};
            }
            else{
                map.put(numbers[i],i);
            }
        }
        
        return null;
    }
}

public class LeetCode167_ver2 {
    public static void main(String[] args){
        int[] numbers = {2,7,11,15};
        int target = 9;
        Solution167 solution = new Solution167();
        int[] result = solution.twoSum(numbers, target);
        System.out.println(Arrays.toString(result));
    }
}
