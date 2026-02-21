package week3.day2;

public class LoginTestdata extends Testdata{
	public void   enterUsername() {
		System.out.println("Entered username---> LoginTestdata");
		
		
	}
	public void   enterPassword() {
		System.out.println("entered password----->LoginTestdata");
	}
   public static void main(String[] args) {
	LoginTestdata LT=new LoginTestdata();
	LT.enterCredentials();
	LT.enterPassword();
	LT.enterUsername();
	LT.navigateToHomePage();
}
	
}

