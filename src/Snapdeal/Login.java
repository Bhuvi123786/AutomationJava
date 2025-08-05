package Snapdeal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Login {

	public static void main(String[] args) {

		WebDriver dri = new EdgeDriver();
		//Login to Amazon Account
		dri.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=15262045589386422393&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9199029&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		dri.manage().window().maximize();
		//Clicking SignIn Button
		dri.findElement(By.xpath("//*[@id=\"nav-link-accountList-nav-line-1\"]")).click();
		//Sending Email
		dri.findElement(By.name("email")).sendKeys("bhuvaneshwar339@gmail.com");
		//Click on submit button
		dri.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
		dri.findElement(By.xpath("//*[@id=\"intention-submit-button\"]/span/input")).click();
		//Enter MobileNO
		dri.findElement(By.xpath("//*[@id=\"ap_phone_number\"]")).sendKeys("6303147784");
		//Enter name
		dri.findElement(By.xpath("//*[@id=\"ap_customer_name\"]")).sendKeys("Bhuvi");
		//Create Password
		dri.findElement(By.xpath("//*[@id=\"ap_password\"]")).sendKeys("Bhuvi@123");
	}

}
