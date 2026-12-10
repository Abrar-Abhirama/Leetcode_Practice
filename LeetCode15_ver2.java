import java.util.*;

class Solution15 {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        
        for (int i = 0; i < nums.length; i++){
            int left = i+1;
            int right = nums.length -1;
            if (i > 0 && nums[i])
        }
        return null;
    }
}

public class LeetCode15_ver2 {
    public static void main(String[] args){
        Solution15 solution = new Solution15();
        int[] nums = {-1,0,1,2,-1,-4};
        List<List<Integer>> result = solution.threeSum(nums);
        System.out.println(result);
    }
}
