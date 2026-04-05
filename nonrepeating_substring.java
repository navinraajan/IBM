package IBM;
import java.util.*;

public class nonrepeating_substring {
	public static void main(String [] args) {
		String str = "abcdabcdfr";
		System.out.println(longestnonrepeating(str));
	}
	public static int longestnonrepeating(String s) {
		Set<Character> maps = new HashSet<Character>();
		int start = 0;
		int maxlength = 0;
		
		for(int end=0;end<s.length(); end++) {
			while(maps.contains(s.charAt(end))) {
				maps.remove(s.charAt(start));
				start++;
			}
			maps.add(s.charAt(end));
			maxlength = Math.max(maxlength, end -start +1);
		}
		return maxlength;
		
	}
}
