package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dymanicwebtable {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		// Total rows (Count Rows in tbody)
		List<WebElement> rows=driver.findElements(By.xpath("//table[@id='taskTable']//tbody[@id='rows']/tr"));
        System.out.println("Total rows:" + rows.size());
        
        //Total Columns (Using Header row)
        List<WebElement> columns=driver.findElements(By.xpath("//table[@id='taskTable']//thead//tr[@id='headers']/th"));
        System.out.println("Total columns:" + columns.size());
        
        //Get Value of a specific cell(i.e 3rd row 2nd column )
        WebElement Cell=driver.findElement(By.xpath("//*[@id=\"rows\"]/tr[3]/td[2]"));
        String Value=Cell.getText();
        System.out.println("Value in 3rd row 2nd column :" + Value);
	}

}
