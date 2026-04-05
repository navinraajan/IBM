//Q1. Phone Number in Words → Digits  [Asked in IBM CIC 2024-25] 
package IBM;
import java.util.*;
public class words_to_strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String input = sc.nextLine();
		System.out.println(converttodigit(input));

	}
	public static String converttodigit(String input) {
		Map<String,String> maps = new HashMap<>();
		maps.put("zero","0");
		maps.put("one","1");
		maps.put("two","2");
		maps.put("three","3");
		maps.put("four","4");
		maps.put("five","5");
		maps.put("six","6");
		maps.put("seven","7");
		maps.put("eight","8");
		maps.put("nine","9");
		String[] words = input.split(" ");
		StringBuilder result = new StringBuilder();
 		
		for(int i=0;i<words.length;i++) {
			if(words[i].equals("double")) {
				String digit = maps.get(words[i+1]);
				result.append(digit).append(digit);
				i++;
				
			}
			else if(words[i].equals("triple")) {
				String digit = maps.get(words[i+1]);
				result.append(digit).append(digit).append(digit);
				i++;
			}
			else {
				
				result.append(maps.get(words[i]));
			}
			
		}
		return result.toString();
		
		
	}

}
