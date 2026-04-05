package IBM;
class Node {
    int data;
    Node next;

   Node(int data) {
        this.data = data;
        this.next = null;
    }
}
public class insertheadnode {
	static Node head;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		head = new Node(5);
		head.next = new Node(6);
		head.next.next  = new Node(3);
		
		inserthead(2);
		print(head);
		
		
	}
	 public static void inserthead(int data) {
	        Node newnode = new Node(data);
	        newnode.next = head;
	        head = newnode; // new head
	    }

	
	public static void print(Node head) {
		if(head ==null) {
			return;
		}
		while(head != null) {
			System.out.println(head.data);
			head = head.next;
		}
		
	}
}
