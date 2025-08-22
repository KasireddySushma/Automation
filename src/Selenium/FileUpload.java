package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement SingleFileInput=driver.findElement(By.id("singleFileInput"));
		String Filepath="C:\\Users\\Admin\\Documents\\Sushma files\\JSN software solutions training\\demogaru.txt";
		SingleFileInput.sendKeys(Filepath);
		
		WebElement MultipleFileinput=driver.findElement(By.id("multipleFilesInput"));
		String Filepath1="C:\\Users\\Admin\\Documents\\Sushma files\\JSN software solutions training\\demogaru.txt";
		String Filepath2="C:\\Users\\Admin\\Documents\\Sushma files\\JSN software solutions training\\demogaru.txt";
		MultipleFileinput.sendKeys(Filepath1);
		MultipleFileinput.sendKeys(Filepath2);
		
	}

}
