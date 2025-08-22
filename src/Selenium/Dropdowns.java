package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		Select dropdown=new Select(driver.findElement(By.name("title")));
		
		//Index
		dropdown.selectByIndex(5);
		//Value
		dropdown.selectByValue("Doctor");
		//Visible text
        dropdown.selectByVisibleText("Father");
        //Year
        Select year=new Select(driver.findElement(By.name("year")));
        year.selectByValue("1938");
        //Month
        Select month=new Select(driver.findElement(By.name("month")));
        month.selectByValue("3");
        //Date
        Select date=new Select(driver.findElement(By.name("date")));
        date.selectByValue("11");
        //License Period
        Select License_Period=new Select(driver.findElement(By.id("user_licenceperiod")));
        License_Period.selectByValue("5");
        //Occupation
        Select Occupation=new Select(driver.findElement(By.id("user_occupation_id")));
        Occupation.selectByValue("4");
        //driver.close();

	}
}
