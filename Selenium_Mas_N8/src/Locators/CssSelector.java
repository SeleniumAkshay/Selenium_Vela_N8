package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		// tagName ID
//		driver.findElement(By.cssSelector("input#email")).sendKeys("ABC");

		// tagName Class
//		driver.findElement(By.cssSelector("input._9npi")).sendKeys("Abc@1234");

		// tagName Attribute
//		driver.findElement(By.cssSelector("button[name='login']")).click();

		// tagName Class Attribute
		driver.findElement(By.cssSelector("a._42ft[data-testid='open-registration-form-button']")).click();

		Thread.sleep(3000);
		driver.quit();

	}

}
