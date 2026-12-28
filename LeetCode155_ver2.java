import java.util.Stack;

class MinStack {

    public  Stack<Integer> stack = new Stack<>();
    public Stack<Integer> minStack = new Stack<>();
    public MinStack() {
       
    }
    
    public void push(int value) {
        stack.push(value);
        if (minStack.isEmpty()){
            minStack.add(value);
        }
        else{
            if (value > minStack.peek()){
                minStack.add(minStack.peek());
            }
            else{
                minStack.add(value);
            }
        }
    }
    
    public void pop() {
        stack.pop();
        minStack.pop();
    }
    
    public int top() {
        return (stack.peek());
    }
    
    public int getMin() {
        return minStack.peek();
    }
}

public class LeetCode155_ver2 {
    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println(minStack.getMin()); // expected: -3
        minStack.pop();
        System.out.println(minStack.top());    // expected: 0
        System.out.println(minStack.getMin()); // expected: -2
    }
}
