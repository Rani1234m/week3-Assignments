package week3.day2;

import java.util.Iterator;

public class Javachallenge2 {

	public static void main(String[] args) {
		String S="A man,a plan, a canal:Panama";
		String S1=S.toLowerCase();
		//System.out.println(S1);
		String replaceAll1=S1.replaceAll("[^a-z]","");
		System.out.println("After replacing the spaces and , "+replaceAll1);
		int len = replaceAll1.length();
		System.out.println("length is "+len);
		String rev="";
		for (int i = len-1; i >=0 ; i--) {
		//System.out.println(replaceAll1.charAt(i));
		rev = rev+replaceAll1.charAt(i);
		}
		System.out.println("reversed string is: "+rev);
		
			boolean equals=replaceAll1.equals(rev);
			System.out.println("Is it a polyndrome? "+equals);
			

		}
		

	}


