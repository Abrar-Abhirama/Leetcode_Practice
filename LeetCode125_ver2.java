class Solution125 {
    public boolean isPalindrome(String s) {
        String cleaned = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        boolean result = true;
        
        for (int i = 0; i < cleaned.length() /2; i++){
            // System.out.println(cleaned.charAt(i));
            // System.out.println(cleaned.charAt(cleaned.length() - i - 1));
            if (cleaned.charAt(i) != cleaned.charAt(cleaned.length() -i - 1)){
                
                return false;
            }
        }

        return result;
    }
}

public class LeetCode125_ver2 {
    public static void main(String[] args){
        Solution125 solution = new Solution125();
        String s = "A man, a plan, a canal: Panamaa";
        boolean result = solution.isPalindrome(s);
        System.out.println(result);
    }
}
