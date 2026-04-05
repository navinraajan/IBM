package IBM;
import java.util.Arrays;
public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {7,6,5,4,3,2,1};
		int target = 16;
		System.out.println(Bsearch(arr,target));

	}
	public static int Bsearch(int [] arr, int target) {
		
		int l = 0;
		int r = arr.length-1;
		boolean asc = true;
		if(arr[l]>arr[r]) {
			asc = false;
		}
		if(asc) {
		while(l<=r) {
			int mid = (l+r)/2;
			if(arr[mid]==target) {
				return mid;
			}
			else if(arr[mid]>target) {
				r = mid-1;
			}
			else {
				l = mid+1;
			}
		}
		}
		
		else {
			while(l<=r) {
				int mid = (l+r)/2;
				if(arr[mid]==target) {
					return mid;
				}
				else if(arr[mid]>target) {
					
					l = mid+1;
				}
				else {
					r = mid-1;
				}
			}
			}
			return -1; 
			
		}
		
	}


