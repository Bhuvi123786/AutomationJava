package Snapdeal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Order {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driv = new EdgeDriver();
		driv.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=319948415409217754&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9199029&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");

		driv.manage().window().maximize();
		driv.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("Apple 16 pro");
		
		driv.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
		driv.findElement(By.xpath("//*[@id=\"ax-atc-EUIC_AddToCart_Search\"]/span/div")).click();
		Thread.sleep(2000);
		driv.findElement(By.xpath("//*[@id=\"nav-cart-count-container\"]")).click();
		driv.findElement(By.xpath("//*[@id=\"sc-buy-box-ptc-button\"]/span/input")).click();
		Thread.sleep(2000);
		//login
		driv.findElement(By.name("email")).sendKeys("bhuvaneshwar339@gmail.com");
		driv.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
		Thread.sleep(2000);
		driv.findElement(By.xpath("//*[@id=\"intention-submit-button\"]/span/input")).click();
		
		driv.findElement(By.xpath("//*[@id=\"ap_phone_number\"]")).sendKeys("6303147784");
		driv.findElement(By.xpath("//*[@id=\"ap_customer_name\"]")).sendKeys("Bhuvi");
		driv.findElement(By.xpath("//*[@id=\"ap_password\"]")).sendKeys("Bhuvi@123");
		Thread.sleep(2000);
		driv.findElement(By.xpath("//*[@id=\"continue\"]")).click();
		
		
	}

}
