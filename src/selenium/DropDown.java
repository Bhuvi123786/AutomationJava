package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.findElement(By.name("title")).sendKeys("Father");
		driver.findElement(By.name("title")).sendKeys("Lord");

		
		/*Select dd = new Select(driver.findElement(By.name("title")));
		
		dd.selectByIndex(5);
		dd.selectByValue("Father");
		dd.selectByVisibleText("Lord");*/
		
		//First name
		driver.findElement(By.name("firstname")).sendKeys("Bhuvi");
		//Surname
		driver.findElement(By.name("lastname")).sendKeys("Jajula");
		//PhoneNumber
		driver.findElement(By.name("phone")).sendKeys("9988555471");
		
		Select dd1 = new Select(driver.findElement(By.name("year")));
		dd1.selectByIndex(50);
		dd1.selectByIndex(55);

		Select dd2 = new Select(driver.findElement(By.name("month")));
		dd2.selectByIndex(3);
		Select dd3 = new Select(driver.findElement(By.name("date")));
		dd3.selectByIndex(3);

		
		

		
		

		
	}

}
