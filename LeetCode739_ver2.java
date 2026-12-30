import java.util.Arrays;
import java.util.Stack;

class Solution739 {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < temperatures.length;i++){
            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                int temp = stack.pop();
                int day = i - temp;
                result[temp] = day;
            }
            stack.push(i);
        }

        return result;
    }
}

public class LeetCode739_ver2 {
    public static void main(String[] args) {
        Solution739 solution = new Solution739();
        int[] temperatures = {73,74,75,71,69,72,76,73};
        int[] result = solution.dailyTemperatures(temperatures);
        System.out.println(Arrays.toString(result));
    }
}
