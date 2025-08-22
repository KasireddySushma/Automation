package Practice;

import java.io.ObjectInputStream.GetField;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Insurance_project {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		// First Name
		driver.findElement(By.id("name")).sendKeys("Sushma");
		
		//Email
		driver.findElement(By.id("email")).sendKeys("Sushma@gmail.com");
		
		//Phone number
		driver.findElement(By.id("phone")).sendKeys("7893486905");
		
		//Address
		driver.findElement(By.id("textarea")).sendKeys("jeedimetla");
		
		//Gender
		driver.findElement(By.id("female")).click();
	   
		//Days
		//driver.findElement(By.id("thursday")).click();
		
		List<WebElement> days=driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input'"));
				
		//input[@type='checkbox' and contains (@class,'form-check-input')]
		System.out.println(days.size());
		
	for(int i=0;i<days.size();i++) {
		days.get(i).click();
	}
	
	//Country
	Select Country=new Select(driver.findElement(By.id("country")));
	Country.selectByValue("india");
}

}
