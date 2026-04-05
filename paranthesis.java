//Q2. Valid Parentheses / Balanced Brackets  [Asked in IBM ASE 2024-25] 
package IBM;
import java.util.*;
public class paranthesis {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println(paran(s));
	}
	public static boolean paran(String s) {
		Stack<Character> stack = new Stack<>();
		for(char ch : s.toCharArray()) {
			if(ch=='('||ch=='{'||ch=='[') {
				stack.push(ch);
			}
			else {
				if(stack.isEmpty()) return false;
				
				char top = stack.peek();
				if((ch==')'&&top!='(')||(ch=='}'&&top!='{')||(ch==']'&&top!='[')) {
					return false;
				}
				else {
					stack.pop();
				}
				
			}
		}
		return stack.isEmpty();
	}

}
