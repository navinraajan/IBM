//Q10. Add Two Numbers (Linked List)  [IBM ASE HackerRank 2025] 
//Problem Statement: 
//Two non-empty linked lists represent non-negative integers in reverse order (each node = one digit). Add the two numbers and return the sum as a linked list. 
//Example: [2,4,3] + [5,6,4] → [7,0,8]  (342 + 465 = 807)  
package IBM;
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}
public class add_linkedlis {
	public static void main(String [] args) {
		ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        // Create second linked list: [5,6,4]
        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        // Call function
        ListNode result = addnumbers(l1, l2);

        // Print result
        printList(result);
		
	}
	 public static void printList(ListNode head) {
	        while (head != null) {
	            System.out.print(head.val + " ");
	            head = head.next;
	        }
	    }
	
	public static ListNode addnumbers(ListNode l1 , ListNode l2) {
		ListNode dummy = new ListNode(0);
		ListNode current = dummy;
		int carry = 0;
		while (l1!=null || l2!=null || carry!=0) {
			int sum = carry;
			if(l1!=null) {
				sum = sum+l1.val;
				l1=l1.next;
				
			}
			if(l2!=null) {
				sum = sum+l2.val;
				l2=l2.next;
			}
			carry = sum/10;
			current.next=new ListNode(sum%10);
			current = current.next;
		}
		return dummy.next;
		
	}
	
}
