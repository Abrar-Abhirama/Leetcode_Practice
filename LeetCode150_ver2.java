import java.util.Stack;
class Solution150 {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < tokens.length; i++){
            if (!tokens[i].equals("+") && !tokens[i].equals("-") && !tokens[i].equals("*") && !tokens[i].equals("/")){
                int num = Integer.parseInt(tokens[i]);
                stack.push(num);
            }
            else{
                int num1 = stack.pop();
                int num2 = stack.pop();
                if (tokens[i].equals("+")){
                    stack.push(num2+num1);
                }
                else if (tokens[i].equals("-")){
                    stack.push(num2-num1);
                }
                else if (tokens[i].equals("*")){
                    stack.push(num2 * num1);
                }
                else{
                    stack.push(num2 / num1);
                }
            }
        }
        
        return stack.pop();
    }
}

public class LeetCode150_ver2 {
    public static void main(String[] args) {
        Solution150 solution = new Solution150();
        String[] tokens = {"10","6","9","3","+","-11","*","/","*","17","+","5","+"};
        int result = solution.evalRPN(tokens);
        System.out.println(result); 
    }
}
