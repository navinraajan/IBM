//Q9. Best Time to Buy Stock (Cumulative Price)  [IBM ASE 2024] 
//Problem Statement: 
//Given an array of daily price changes, find the minimum cumulative stock price (best time to buy). The cumulative price on day i is the sum of changes from day 1 to day i. 
//Example: Input [-39957,-17136,35466,21820,-26711] → Output: -57093 (buy on Day 2)
package IBM;
import java.util.Arrays;
public class stockprediction {
	public static void main(String [] args) {
		int [] arr = {-39957,-17136,35466,21820,-26711};
		Arrays.toString(arr);
		System.out.println(stock(arr));
	}
	public static int stock(int [] nums) {
		int sum = 0;
		int minimum = Integer.MAX_VALUE;
		for(int i=0;i<nums.length;i++) {
			sum= sum+nums[i];
			minimum = Math.min(sum, minimum);
		}
		return minimum;
	}

}
