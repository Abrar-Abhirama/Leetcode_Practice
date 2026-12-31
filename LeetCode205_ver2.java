class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution206 {
    public ListNode reverseList(ListNode head) {
        ListNode before = null;
        while (head != null){
           ListNode temp = head.next;
           head.next = before;
           before = head;
           head = temp;               
        }
        
        return before;
    }
}

public class LeetCode205_ver2 {
    public static void main(String[] args){
        ListNode head = new ListNode(1,
            new ListNode(2,
                new ListNode(3,
                    new ListNode(4,
                        new ListNode(5)))));

        Solution206 solution = new Solution206();
        ListNode result = solution.reverseList(head);

        while (result != null) {
            System.out.print(result.val);
            if (result.next != null) System.out.print(" -> ");
            result = result.next;
        }
        System.out.println();
    }
}
