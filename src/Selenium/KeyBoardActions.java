package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://text-compare.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("text1")).sendKeys("Welcome to the Selenium");
		Actions Act=new Actions(driver);
		
		//Select the Text
		Act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		
		//Copy the text
		Act.keyDown(Keys.CONTROL).sendKeys("c").keyDown(Keys.CONTROL).perform();
		

	}

}
