package Tests;

import java.util.ArrayList;
import java.util.List;

public class practice2 {
	
	public static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}
		for(int i =2; i<Math.sqrt(n); i++) {
			if(n%i ==0) {
				return false;
			}
		}
		return true;
		
	}
	public static boolean isPalindrom(int n) {
		int original =n;
		int sum =0;
		while(n>0) {
			sum+=n%10;
			n/=10;
		}
		return original ==sum;
	}
	public static boolean isPalindromNumber(int n, int original,int rev) {
		if(original ==0) {
			original =n;
		}
		if(n==0) {
			return original ==rev;
		}
		return isPalindromNumber(n/10, original,rev+=n*10);
	}
	
	public static void printFirstUpperCase(String str) {
		char ch []=str.toCharArray();
		for(char ch1 :ch) {
			if(Character.isUpperCase(ch1)) {
				System.out.println(ch1);
				return;
			}
		}
	}
	
	public static List<Integer> printFibonacciseries(List<Integer> series,int n){
	if(series ==null) {
		series =new ArrayList<>();
	}
	if (n <= 0) return series;
	if(series.size()==0) {
	series.add(0);
	 return printFibonacciseries( series,n-1);}
	
	if(series.size()==1) {
	series.add(1);
	return printFibonacciseries(series,n-1);
	}
	int size = series.size();
	int next =series.get(size -1)+series.get(size-2);
	series.add(next);
		return printFibonacciseries(series ,n-1);
	}
	public static boolean isPrimeNumber(int n, int i) {
		if(n<=1) return false;
		if(i>Math.sqrt(n)) return true;
		if(n%i ==0) return false;
		return isPrimeNumber(n,i);
	}
	
	public static List<Integer> printFibonacci(int n){
		List<Integer> series = new ArrayList<>();

		if(n<=0) 
		return series;
		series.add(0);

		if(n==1) 
		return series;
		series.add(1);

		for(int i =2; i<n; i++) {
		int next =series.get(i-1)+series.get(i-2);
		series.add(next);
		}
		return series;
	}
	public static void main(String[] args) {

		System.out.println(printFibonacciseries(null, 5));
		System.out.println(printFibonacci(-1));

	}
	
	
	
}
