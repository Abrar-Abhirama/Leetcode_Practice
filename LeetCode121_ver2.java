class Solution122{
    
}

public class LeetCode121_ver2 {
    while (left < right && nums[left] == nums[left + 1]) {
    left++;
}
while (left < right && nums[right] == nums[right - 1]) {
    right--;
}
left++;
right--;
}
