package IBM;
import java.util.Arrays;
public class selectionsort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  [] arr = {2,1,4,3,6,5,7};
		Ssort(arr);
		System.out.println(Arrays.toString(arr));

	}
	public static void Ssort(int [] arr) {
		for(int i=0;i<arr.length;i++) {
		int min = arr[i];
		int index = i;
		for(int j=i+1;j<arr.length;j++) {
			if(arr[j]<arr[i]) {
				min = arr[j];
				index=j;
			}
			
		}
		int temp = arr[i];
		arr[i] = arr[index];
		arr[index] = temp;
	}
	}
}
