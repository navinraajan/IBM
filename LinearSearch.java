package IBM;
import java.util.*;
public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {2,4,5,6,7,8};
		int target = 16;
		System.out.println(lsearch(arr, target));
		String s = "navinraajan";
		char targets = 'i';
		System.out.println(lsearchstring(s,targets));
		int [] [] arr1 = {{2,3,5},{4,6},{0,9,8,7}};
		int targetss = 4;
		System.out.println(Arrays.toString(lsearcharray(arr1,targetss)));
		

	}
	public static int lsearch(int [] arr, int target) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				return i;
			}
		}
		return -1;
	}
	public static int lsearchstring(String s, char target) {
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==target) {
				return i;
			}
		}
		return -1;
	}
	public static int []lsearcharray(int [][] arr,int target) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j]==target) {
					return new int [] {i,j};
				}
			}
		}
		return new int [] {-1,-1};
	}
}

