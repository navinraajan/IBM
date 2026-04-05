package IBM;
import java.util.*;
public class firstnon_repeating {
	public static void main(String [] args) {
		String str = "wweerrdds";
		System.out.println(nonrepeating(str));
	}
	public static char nonrepeating(String s) {
		Map<Character,Integer> maps = new HashMap<>();
		for(char c : s.toCharArray()) {
			maps.put(c,maps.getOrDefault(c,0)+1);

		}
		for(char c : s.toCharArray()) {
			if(maps.get(c)==1) {
				return c;
			}
		}
		return '_';
		
	}
	
		
	}


