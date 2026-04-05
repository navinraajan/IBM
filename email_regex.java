//Q4. Email Validation using Regex  [Asked in IBM 2024 Coding Exam] 
package IBM;
import java.util.*;
import java.util.regex.*;
public class email_regex {
	public static void main(String [] args) {
	Scanner sc = new Scanner(System.in);
	String s = sc.nextLine();
	System.out.println(valid(s));
	}
	public static boolean valid(String s) {
		String regex = "^[a-z]{1,6}([_0-9]{0,4})?@hackerrank.com$";
		return s.matches(regex);
	}
}
