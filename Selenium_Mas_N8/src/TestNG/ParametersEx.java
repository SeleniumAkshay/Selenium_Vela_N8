package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersEx {

	@Parameters({ "url", "username" })
	@Test
	public void demo(String baseUrl, String un) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(baseUrl);

		driver.findElement(By.name("email")).sendKeys(un);

		Thread.sleep(3000);
		driver.quit();

	}

}
