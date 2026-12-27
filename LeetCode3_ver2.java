import java.util.HashSet;

class Solution3 {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        char[] chars = s.toCharArray();
        int right = 0;
        int left = 0;
        int max =0;
        while (right < chars.length){
            if (!set.contains(chars[right])){
                set.add(chars[right]);
            }
            else{
                while(chars[left] != chars[right]){
                    set.remove(chars[left]);
                    left++;
                }
                set.remove(chars[left]);
                left++;
                set.add(chars[right]);
            }

            max = Math.max(max, set.size());
            right++;

        }
        return max;
    }
}


public class LeetCode3_ver2 {
    public static void main(String[] args) {
        Solution3 solution = new Solution3();
        String s = "eea";
        int result = solution.lengthOfLongestSubstring(s);
        System.out.println(result);
    }
}
