package IBM;

public class sliding_window {
	public static void main(String [] args) {
		String [] s = {"error","error","error","ok","error","error","error","ok"};
		System.out.println(count(s));
	}
	public static int count(String [] s) {
		int count=0;
		for(int i=0;i<s.length-3;i++) {
			if(s[i].equals("error")&&s[i+1].equals("error")&&s[i+2].equals("error")) {
				count++;
			}
		}
		return count;
	}
}
