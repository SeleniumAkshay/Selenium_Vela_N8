package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_InDep_Amazon {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");

		Thread.sleep(2000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("redmi" + Keys.ENTER);
		Thread.sleep(4000);
		driver.findElement(By.xpath(
				"(//span[contains(text(),'REDMI Note 15 Pro+ 5G')])[1]/../../../../div[3]/div[1]/div[1]/div[1]/div[2]/div[1]/a/span[1]/span[1]"))
				.click();

//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click();", ele);

		Thread.sleep(3000);
		driver.quit();

	}

}
