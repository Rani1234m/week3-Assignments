package week3.day2;

public class Edge extends Browser {
	public void takeSnap() {
		System.out.println("takeSnap----->Edge");
	}
	public void clearCookies() {
		System.out.println("clearcookies------>Edge");
	}
public static void main(String[] args) {
	Edge E=new Edge();
	E.clearCookies();
	E.closeBrowser();
	E.navigateBack();
	E.takeSnap();
}
}
