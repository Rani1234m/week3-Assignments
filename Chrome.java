package week3.day2;

public class Chrome extends Browser {
	public void openIncognito() {
		System.out.println("openIncognito---->chromeclass");
	}
	public void clearCache() {
		System.out.println("clearcache----->chromeclass");
	}
    public static void main(String[] args) {
	Chrome c=new Chrome();
	c.openURL();
	c.navigateBack();
	c.openIncognito();
	c.clearCache();
}
}
