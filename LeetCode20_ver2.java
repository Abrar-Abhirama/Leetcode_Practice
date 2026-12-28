import java.util.Stack;

class Solution20 {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        char chars[] = s.toCharArray();
        
        for (int i = 0; i < s.length();i++){
            if (chars[i] == '(' || chars[i] == '{' || chars[i] == '['){
                stack.add(chars[i]);
            }
            else{
                if (stack.isEmpty()){
                    return false;
                }
                char temp = stack.pop();       
                if ((chars[i] == ')' && temp == '(') || (chars[i] == '}' && temp == '{') || (chars[i] == ']' && temp == '[') ){
                    continue;
                }
                else{
                    return false;
                }
            }
        }

        if (!stack.isEmpty()){
            return false;
        }
        return true;
    }
}

public class LeetCode20_ver2 {
    public static void main(String[] args) {
        Solution20 solution = new Solution20();
        String s = "()[{)}]{}";
        boolean result = solution.isValid(s);
        System.out.println(result);
    }
}
