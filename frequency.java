//Q3. Run-Length Encoding  [Asked in IBM ASE Technical Round 2024] 

package IBM;
import java.util.*;
public class frequency {
	public static void main(String [] args) {
	Scanner sc = new Scanner(System.in);
	String n = sc.nextLine();
	System.out.println(freq(n));
	}
	public static String freq(String input) {
		StringBuilder s = new StringBuilder();
		int count = 1;
		for(int i=1;i<=input.length();i++) {
			if(i<input.length()&&input.charAt(i)==input.charAt(i-1)) {
				count++;
			}
			else {
				s.append(input.charAt(i-1));
				if(count>1) {
					s.append(count);
				}
				count=1;
			}
		}
		return s.toString();
		
	}
}
