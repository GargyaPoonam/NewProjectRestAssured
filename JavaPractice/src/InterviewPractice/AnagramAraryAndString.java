package InterviewPractice;
import java.util.*;
public class AnagramAraryAndString {
	
	
	
	public static void main(String[] args) {
		AnagramAraryAndString obj = new AnagramAraryAndString();
	//	obj.anagramString("listen", "silent");
obj.AnagramListArray();
	}
	public void anagramString(String str1, String str2) {
		char CharArray1 [] =(str1.toCharArray());
		char charArray2 []= str2.toCharArray();
		Arrays.sort(CharArray1);
		Arrays.sort(charArray2);
		if(Arrays.equals(CharArray1, charArray2)) {
	     System.out.println("Strings are anagrams");
		}else {
	    System.out.println("Strings are not anagrams");
		}
	}
	
	public void AnagramListArray() {
		List<String> list = new ArrayList<>(Arrays.asList("eye", "yee", "eey"));
		Set<String> set = new LinkedHashSet<>();
		for(String array: list) {
			char CharArray[] =array.toCharArray();
			Arrays.sort(CharArray);
			set.add(new String(CharArray));
		}
		System.out.println(set.size());
		if (set.size()==1) {
			System.out.println("List is anagram");
		}
		else {
			System.out.println("list is not anagram");
		}
	}
	public void anagramStringArray() {
		String array[] = {"kanak", "nakak","kkaan"};
		Set<String> set = new HashSet<>();
		for(String str :array) {
		char ch[] =str.toCharArray();	
		Arrays.sort(ch);
		set.add(new String(ch));
		}
		if(set.size()==1) {
			System.out.println("Array is anagram");	
		}else {
			System.err.println("array is not Anagram");
		}
	}
}
