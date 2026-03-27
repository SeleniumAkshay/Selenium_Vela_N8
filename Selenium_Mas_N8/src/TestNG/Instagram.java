package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Instagram {

	@Test
	public void instagram() throws InterruptedException {
		System.out.println("Instagram");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.instagram.com");

		System.out.println(driver.getPageSource());
//		driver.findElement(By.id("afcfqw")).click();

		Thread.sleep(3000);
		driver.quit();
	}

}
