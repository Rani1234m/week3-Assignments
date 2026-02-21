package week4.marathan;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amzonserach {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		ChromeDriver driver=new ChromeDriver();
		//load the url
		driver.get(" https://www.amazon.in/ ");
		//maximize window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//enter Bags for boys
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Bags for boys");
		//select serched suggestions
		driver.findElement(By.id("nav-search-submit-button")).click();
		//printing the number of items
		String resultsCount = driver.findElement(By.xpath("((//span[@class='rush-component']/div/h1)//h2/span)[1]")).getText();
		System.out.println(resultsCount);
		//safari click
		driver.findElement(By.xpath("(//div[@id='brandsRefinements']/ul/span/span)[1]/li/span/a/div/label/i")).click();
		//click American tourister
		driver.findElement(By.xpath("(//div[@id='brandsRefinements']/ul/span/span)[2]/li/span/a/div/label/i")).click();
		//sort by
		driver.findElement(By.xpath("//span[@class='a-button-inner']/span")).click();
		Thread.sleep(2000);
		//newarrivals
		driver.findElement(By.xpath("(//div[contains(@class,'a-popover') and @aria-hidden='false'])/descendant::a[text()='Newest Arrivals']")).click();
		//
		Thread.sleep(5000);
		//first product
		
		String nameDicount = driver.findElement(By.xpath("(//div[@role='listitem'])[1]/descendant::h2[2]/span")).getText();
		System.out.println("Product Name & Discount: "+nameDicount);
		//title
		System.out.println(driver.getTitle());
		driver.quit();
		
		
		
	
								

	}

}
