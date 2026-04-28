package InterviewPractice;
import java.util.*;
public class findMaxMinNumber {

	public static void main(String[] args) {
		
		FindMaxNumberInArray();
		FindSecondmaxNumber();
	}
	
	public static void FindMaxNumberInArray() {
		int arr [] = {0,3,2,1,5,4,9,0};
		int max =arr[0];
		for( int i =0; i<arr.length; i++) {
			if(arr[i]>max) {
				max =arr[i];
			
				
			}
		}
		System.out.println(max);
	}
public static void FindSecondmaxNumber() {
	int arr [] = {0,3,2,1,5,4,9,0};
	int temp;
	for(int i=0; i<arr.length; i++) {
		for (int j =i+1; j<arr.length; j++) {
			if(arr[i]>arr[j]) {
              temp =arr[i];
              arr[i]=arr[j];
              arr[j]=temp;
			}
		}
	}
	System.out.println(Arrays.toString(arr));
	System.out.println(arr[arr.length -2]);
}
}
