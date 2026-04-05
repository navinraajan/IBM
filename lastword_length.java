//Q14. Find Last Word Length  [IBM 2024 Online Assessment] 
//Problem Statement: 
//Find the length of the last word in a string. Words are separated by one or multiple spaces. Handle leading/trailing spaces. 
//Example: 'Hello World ' → 5  |  '   fly me   to   the moon  ' → 4 
package IBM;

public class lastword_length {
	public static void main(String [] args) {
		String s = "  fly me  to  the moon  is";
		System.out.println(length(s));
	}
	public static int length(String str) {
		int count=0;
		int i=str.length()-1;
		while(i>=0 && str.charAt(i)==' ') {
			i--;
		}
		while(i>=0&&str.charAt(i)!=' ') {
			count++;
			i--;
		}
		return count;
		
	}

}
