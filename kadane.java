//Q8. Max Subarray Sum — Kadane's Algorithm  [IBM 2024-25] 
//Problem Statement: 
//Given an array of integers (can be negative), find the contiguous subarray with the largest sum. 
//Example: [-2,1,-3,4,-1,2,1,-5,4] → 6 (subarray [4,-1,2,1]) 
package IBM;

import java.util.Arrays;

public class kadane {
	public static void main(String [] args) {
		int [] arr = {-2,1,-3,4,-1,2,1,-5,4};
		Arrays.toString(arr);
		System.out.println(max(arr));
	}
	public static int max(int [] nums) {
		int currentsum = nums[0];
		int maxsum = nums[0];
		for(int i=1;i<nums.length;i++) {
			currentsum = Math.max(nums[i],currentsum+nums[i]);
			maxsum = Math.max(maxsum, currentsum);
			
		}
		return maxsum;
	}

}
