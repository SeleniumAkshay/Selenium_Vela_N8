package Popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildTab {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");

		String id = driver.getWindowHandle();
		System.out.println(id);

		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone" + Keys.ENTER);
		driver.findElement(By.xpath("(//span[contains(text(),'iPhone ')])[1]")).click();

		System.out.println();
		Set<String> ids = driver.getWindowHandles();
		ids.remove(id);
		for (String amazon : ids) {
			System.out.println(amazon);
			driver.switchTo().window(amazon);
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[contains(@class,'a-icon-radio-inactive')]")).click();

		Thread.sleep(3000);
		driver.quit();

	}

}
