package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class SauceDemo {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();
		//Add to Cart
		driver.findElement(By.name("add-to-cart-sauce-labs-backpack")).click();
		
		//to get the price
		
		WebElement Price=driver.findElement(By.xpath("//*[@class='inventory_item_price' and contains(normalize-space(),'29.99')]"));
		System.out.println("Price:"+Price.getText());
		
		//View Cart
		//driver.findElement(By.id(null)
	}

}
