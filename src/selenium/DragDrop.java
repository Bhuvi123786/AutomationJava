package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver d = new EdgeDriver();
		d.get("https://testautomationpractice.blogspot.com/");
		
		WebElement drag = d.findElement(By.xpath("//*[@id=\"draggable\"]/p"));
		WebElement drop = d.findElement(By.xpath("//*[@id=\"droppable\"]"));
		
		Actions act = new Actions(d);
		Thread.sleep(5000);
		act.dragAndDrop(drag, drop).perform();
	}

}
