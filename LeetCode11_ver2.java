class Solution11 {
    public int maxArea(int[] height) {
        int temp = 0;
        int left = 0;
        int right = height.length -1;
        for (int i = 0; i < height.length - 1;i++){
            while (left < right){
                int lowest = Math.min(height[left], height[right]);
                int total = (right - left) * lowest;
                temp = Math.max(total, temp);

                if(height[left] < height[right]){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
     
        return temp;
    }
}

public class LeetCode11_ver2 {
    public static void main(String[] args){
        Solution11 solution = new Solution11();
        int[] height = {1,8,6,2,5,4,8,3,7};
        int result = solution.maxArea(height);
        System.out.println(result);
    }
}
