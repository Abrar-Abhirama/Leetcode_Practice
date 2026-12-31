class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution21 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode result = new ListNode();
        ListNode temp = result;

        while (list1 != null && list2 != null){
            if (list1.val > list2.val){
                result.next = list2;
                list2 = list2.next;
                result = result.next;
            }
            else{
                result.next = list1;
                list1 = list1.next;
                result = result.next;
            }
        }

        if (list1 != null) {
            result.next = list1;
        } 
        else {
            result.next = list2;
        }
        return temp.next;
    }
}


public class LeetCode21_ver2 {
    public static void main(String[] args){}

}
