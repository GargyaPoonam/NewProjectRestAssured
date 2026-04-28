package Tests;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Practice1 {
	
	
	public static boolean isPrimeNumber(int n, int i) {
		if(n<=1) {
			return false;
		}
		 if (i > Math.sqrt(n)) return true;
			if(n%i ==0) 
				return false;
					
		 return isPrimeNumber(n ,i);
	}
	public static boolean isPrimeNumberNonRecursive(int n ) {
		if(n<=1) {
			return false;
		}
		for(int i =2; i <= Math.sqrt(n); i++) {
		
			if(n%i ==0) {
				return false;
		}	
		}
		 return true;
	}
	public static boolean isArmStrong(int n) {
		int original =n;
		int digit =String.valueOf(n).length();
		int sum =0;
		while(n>0) {
			sum+=Math.pow(n%10, digit);
			n/=10;
		}
		return original ==sum;
	}
	
	public static boolean isArmStrongRecursive(int n, int digits,int original) {
		if(digits ==0) {
			digits =String.valueOf(n).length();
			original =n;
		}
		if(n ==0) {
			return  original ==0;
		}
		int value= (int) Math.pow(n%10, digits);
		if(n/10 ==0) {
			return original ==value;
		}
		return isArmStrongRecursive(n/10,digits, original-value);
	}
	public static boolean isPalindrom(int n) {
		int sum =0;
		int original =n;
		while(n>0) {
			sum+= n%10;
			n/=10;
		}
		return original==sum;
	}
	
	public static boolean isPalindromRecursive(int n, int rev, int original) {
	    // initialize original only in first call
	    if (original == 0) {
	        original = n;
	    }

	    // base condition
	    if (n == 0) {
	        return original == rev;
	    }

	    return isPalindromRecursive(n / 10, rev * 10 + n % 10, original);
	}
	public static boolean isStringAnagram(String str1, String str2) {
		char ch1 [] =str1.toCharArray();
		char ch2 [] = str2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);	
		
		return Arrays.equals(ch1, ch2);
		
	}
	public static int calculateFactorial(int n) {
		if(n==0 || n==1) {
			return 1;
		}
		return n*calculateFactorial(n-1);
	}
	public static List<Integer> FibonacciSeriesRecursive(int n,List<Integer> series){
		if (series == null) {
	        series = new ArrayList<>();
	    }

	    if (n <= 0) return series;

	    if (series.size() == 0) {
	        series.add(0);
	        return FibonacciSeriesRecursive(n - 1, series);
	    }

	    if (series.size() == 1) {
	        series.add(1);
	        return FibonacciSeriesRecursive(n - 1, series);
	    }

	    int size = series.size();
	    int next = series.get(size - 1) + series.get(size - 2);
	    series.add(next);

	    return FibonacciSeriesRecursive(n - 1, series);
	}
	
	public static String reverseString(String str) {
		String rev="";
		char ch[] = str.toCharArray();
		for(int i=str.length()-1; i>=0;i++) {
			rev+=ch[i];
		}
		return rev;
	}
	
	public static String reverserecursive(String str) {
		if(str==null || str.length()<=1) {
			return str;
		}
		return reverserecursive(str.substring(1)) + str.charAt(0);
	}
	
	public static List<Integer> FibSeries(int n){
		List<Integer> list = new ArrayList<>();
		if(n==0) {
			return list;
		}
		list.add(0);
		if(n==1) {
			return list;
		}
		list.add(1);
		for(int i=0; i<=n; i++) {
			int next = list.get(i-1)+list.get(i-2);
			list.add(next);
		}
		return list;
	} 
	
	public static void JsonFileReader() throws IOException {
		ObjectMapper mapper = new ObjectMapper();
		JsonNode root  = mapper.readTree(new File(""));
		Stack<JsonNode> stack = new Stack<>();
		stack.push(root);
	while(!stack.isEmpty())	{
		JsonNode node =stack.pop();
		if(node.isObject()) {
			Iterator<Map.Entry<String, JsonNode>> fields = node.fields();
			while(fields.hasNext()) {
				Map.Entry<String, JsonNode> entry =fields.next();
				String key = entry.getKey();
				JsonNode value = entry.getValue();
				stack.push(value);
				
			}
			
		}
		else if(node.isArray()) {
			for(JsonNode item :node) {
				stack.push(item);
				
			}
		}else {
			System.out.println(node.asText());
		}
	}
	}
	public static void patternprint(int n) {
		
		for(int i =0; i<n; i++) {
			for(int j=i; j>=0; j--) {
			System.out.print("*");
		}System.out.println();
		}
	}
	
	public static void main(String [] args) {
	
		System.out.println(isStringAnagram("poonam", "silent"));
		System.out.println(calculateFactorial(3));
		System.out.println(FibonacciSeriesRecursive(5,  null));
		System.out.println(isPrimeNumber(2,2));
		System.out.println(isPalindromRecursive(2,0,0));
		System.out.println(isArmStrongRecursive(153,0,0));
		System.out.println(isPrimeNumberNonRecursive(10));
		patternprint(5);

	}

}
