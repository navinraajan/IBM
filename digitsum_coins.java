//Q5. Coin Box — Maximum Coins by Digit Sum  [Asked in IBM Campus 2025] 
//Problem Statement: 
//Given an array 'nums' of size N, the low limit is min(nums) and high limit is max(nums). For every integer ID in [low, high], compute the digit sum and place the coin in that box. Find the box with the most coins. 
//Example: nums=[1,5,3] → range [1,5]. IDs: 1→box1, 2→box2, 3→box3, 4→box4, 5→box5. Answer: 1 
package IBM;
import java.util.*;
import java.util.Arrays;

public class digitsum_coins {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		int occ = sc.nextInt();
		int [] nums = new int [occ];
		for(int i=0;i<occ;i++) {
			System.out.println("enter the number:");
			nums[i] = sc.nextInt();
		}
		System.out.println(maxcoins(nums));
		
		
	}
	public static int digitsum(int n) {
		int sum = 0;
		while(n>0) {
			sum = sum+n%10;
			n=n/10;
			}
		return sum;
	}
	public static int maxcoins(int [] box) {
		Arrays.sort(box);
		int low = box[0];
		int high = box[box.length-1];
		Map<Integer,Integer> maps = new HashMap<>();
		for(int i=low;i<=high;i++) {
			int sum = digitsum(i);
			maps.put(sum, maps.getOrDefault(sum,0)+1);
		}
		int max= 0;
		for(int val : maps.values()) {
			if(val>max) {
				max = val;
			}
		}
		return max;
		
		
	}
	
}