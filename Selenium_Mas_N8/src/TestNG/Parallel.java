package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Parallel {

	@Test(invocationCount = 5,threadPoolSize = 5)
	public void delete() throws InterruptedException {
		System.out.println("Delete");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com");

		Thread.sleep(1000);
		driver.quit();
	}

}
