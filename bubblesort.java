package IBM;
import java.util.Arrays;
public class bubblesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {6,4,0,11,3,9,88,6,4};
		bsortasc(arr);
		System.out.println(Arrays.toString(arr));
		bsortdesc(arr);
		System.out.println(Arrays.toString(arr));
	}
	public static void bsortasc(int [] arr) {
		int n = arr.length;
		for(int i=0;i<n-1;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
				
			}
		}
	}
	public static void bsortdesc(int [] arr) {
		int n = arr.length;
		for(int i=0;i<n-1;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(arr[j]<arr[j+1]) {
					int temp = arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
				
			}
		}
	}
	

}
