package week3.day1;

import java.util.Arrays;

public class Findmissingelement1 {

	public static void main(String[] args) {
		//missing elements
		int[]elements= {1, 4,3,2,8, 6, 7};
		//sort the number
		Arrays.sort(elements);
		for (int i = 1; i < elements.length; i++) {
			if(i != elements[i-1]) {
				System.out.println("missing element -"+ + i);
				break;
			}
			
		}

	}

}
