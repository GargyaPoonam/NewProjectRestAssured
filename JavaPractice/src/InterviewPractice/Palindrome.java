package InterviewPractice;
public class Palindrome {

	public static void main(String[] args) {
		palindrome(1001);	
		 if (isPrimeNumber(3)) { // if number is not divisor by 1 and itself it has multiple divisor than numer is not prime
			    System.out.println("Number is prime");
			} else {
			    System.err.println("Number is not prime");
			}
		 System.out.println(factorialNumber(4));
		 System.out.println(factrecursive(5));
		 fibnaci(3);
		 for(int i =0; i<=5; i++) {
			 System.out.print(fibrec(i)+" ,");
			 
	}
		 System.out.println();
	}
	public static void palindrome(int num) {
		int rev =0;
		int temp =num;
		while(num!=0) {
			rev= rev*10+ num%10; 
			num =num/10;
		}
		if(rev==temp) {
		System.out.println("number is palindrom");	
		}else {
			System.out.println("number is not palindrome");
		}
	}
	
	public static boolean isPrimeNumber(int num) {
		
	
		if(num<=1) {
			return false;
		}
	 for(int i =2; i*i<=num; i++) {
		 if(num%i ==0) {
			return false; 
		 }
	 }
	
	 return true;
	 
	}
	public  static long factorialNumber(int num) {
		
		long fact =1;
		for(int i =1;  i<=num; i++) {
			fact*=i;
		}
		return fact;
	}
	public static long factrecursive(int num) {
		if(num==0 || num==1) {
			return 1;
		}
		return num*factrecursive(num-1);
	}
	public static void fibnaci(int num) {
		int firstnum =0; 
		int secondnum =1;
		for(int i =0; i<=num; i++) {
			System.out.print(firstnum +" ,");
			int next = firstnum+secondnum;
			firstnum =secondnum;
			secondnum =next;
		}
	    System.out.println();

}
	public static int fibrec(int num) {
		if (num == 0) {
			return 0;
		}
		if (num == 1) {
			return 1;
		}
		return fibrec(num - 1) + fibrec(num - 2);
	}
}
