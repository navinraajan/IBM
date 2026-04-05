//Q11. Detect Cycle in Linked List — Floyd's Algorithm  [IBM 2024-25] 
//Problem Statement: 
//Given a linked list, determine if it has a cycle in it. 
package IBM;


public class detectcycle {

    public static void main(String[] args) {

        // 🔹 Create linked list: 1 → 2 → 3 → 4 → 5
        ListNode head = new ListNode(1);
        ListNode second = new ListNode(2);
        ListNode third = new ListNode(3);
        ListNode fourth = new ListNode(4);
        ListNode fifth = new ListNode(5);

        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;
        fifth.next = head;
        boolean result = hasCycle(head);

        if (result) {
            System.out.println("Cycle detected");
        } else {
            System.out.println("No cycle");
        }
    }

    // Floyd’s Cycle Detection Algorithm
    public static boolean hasCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;         
            fast = fast.next.next;    

            if (slow == fast) {
                return true; 
            }
        }

        return false; 
    }
}