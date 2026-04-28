package parctice;

import java.util.Arrays;

public class Practice {
	public static int [] sortAray() {
		int array[] = {1,0,3,0,2,0,4,5,2,6,1,71,81,91,1};
		Arrays.sort(array);
	 return array;	
	}
	
	public static int maxNumber(int [] array) {
	//	array = {0,1,4,2,35,67,8,2,31};
		int max =array[0];
		for(int i=0;i<array.length; i++) {
			if(max<array[i]) {
				max =array[i];
			}
		}
		return max;
	}
	public static int max2Number(int [] array) {
		//	array = {0,1,4,2,35,67,8,2,31};
		int max;
			for(int i=0;i<array.length; i++) {
				for(int j=i+1; j<array.length; j++) {
				if(array[i]>array[j]) {
					max =array[i];
					array[i]=array[j];
					array[j] =max;
				}
			}}
			return array[array.length - 2];
		}
	public static int min2Number(int[] array) {
	    return Arrays.stream(array).min().getAsInt();
	}
	
	public static boolean isPrimeNumber(int n) {
		if(n<=1) {
			return false;
		}
		for(int i =2; i<Math.sqrt(n); i++) {
			if(n%i==0) {
				return false;
			}
			
		}
		return true;
	}
	
	public static boolean isArmstrong(int n) {
		int original =n;
		int sum =0;
		int digits = String.valueOf(n).length();
		while(n>0) {
			int digit =n%10;
			sum+=Math.pow(digit, digits);
			n=n/10;
		}
		return sum ==original;
	}
	public static void main(String[] args) {
		System.out.println(Arrays.toString( sortAray()));
int [] array = {0,1,4,2,35,67,8,2,31};
System.out.println(maxNumber(array));
System.out.println(max2Number(array));
System.out.println(min2Number(array));
System.out.println(isPrimeNumber(51));
System.out.println(isArmstrong(15));

	}

	
}
