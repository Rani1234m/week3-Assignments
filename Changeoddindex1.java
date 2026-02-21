package week3.day1;

public class Changeoddindex1 {

	public static void main(String[] args) {
	String test = "changeme";
	
	char[] c =test.toCharArray();
	   int len = c.length;
	for (int i = len-1; i >=0; i--) {
		if (i%2==1) {
			c[i] = Character.toUpperCase(c[i]);
			//System.out.println(Character.toUpperCase(c[i]));
			}
		
		}
	System.out.println(c);
	}
}
	
		



