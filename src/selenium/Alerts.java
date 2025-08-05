package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver dr = new EdgeDriver();
		dr.get("https://demo.automationtesting.in/Alerts.html");
		dr.manage().window().maximize();
		dr.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a")).click();
		dr.findElement(By.xpath("//*[@id=\"OKTab\"]/button")).click();
		Thread.sleep(2000);
		dr.switchTo().alert().accept();
		
		dr.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a")).click();
		dr.findElement(By.xpath("//*[@id=\"CancelTab\"]/button")).click();
		dr.switchTo().alert().dismiss();
		Thread.sleep(3000);
		
		dr.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a")).click();
		dr.findElement(By.xpath("//*[@id=\"Textbox\"]/button")).click();
	     Alert alt = dr.switchTo().alert();
	     alt.sendKeys("Bhuvi");
	     alt.accept();
		

	}

}
