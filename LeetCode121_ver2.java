class Solution121 {
    public int maxProfit(int[] prices) {
        int result = 0;
        int min = 999999;
        for (int i = 0; i < prices.length ;i++){
            min = Math.min(min, prices[i]);
            result = Math.max((prices[i] - min), result);
        }
       
        return result;
    }
}


public class LeetCode121_ver2 {
    public static void main(String[] args) {
        Solution121 solution = new Solution121();
        int[] prices = {16,10,5,3,1,15};
        int result = solution.maxProfit(prices);
        System.out.println(result);
    }
}

