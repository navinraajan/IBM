//Q6. Sort Array of 0s, 1s, and 2s — Dutch National Flag  [IBM 2024-25] 

package IBM;

import java.util.Arrays;

public class sort_withoutfunc {
	public static void main(String [] args) {
		int [] n = {2,1,0,2,1,2};
		sorting(n);
		System.out.println(Arrays.toString(n));
		
	}
	public static void swap(int [] arr,int i,int j) {
		int temp = arr[i];
		arr[i]=arr[j];
		arr[j] = temp;
	}
	public static void sorting(int  [] nums) {
		int low=0;
		int mid = 0;
		int high = nums.length-1;
		while(mid<=high) {
		if(nums[mid]==0) {
			swap(nums,low,mid);
			low++;
			mid++;
		}
		else if(nums[mid]==1) {

			mid++;
		}
		else {
			swap(nums,mid,high);
			high--;
		}
	}
	}
	
}
