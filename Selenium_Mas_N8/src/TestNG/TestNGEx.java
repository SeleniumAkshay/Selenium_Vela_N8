package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNGEx {

	@Test(priority = 2)
	public void delete() throws InterruptedException {
		System.out.println("Delete");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com");

		Thread.sleep(1000);
		driver.quit();
	}

	@Test(priority = 0)
	public void create() throws InterruptedException {
		System.out.println("Create");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in");

		Thread.sleep(1000);
		driver.quit();
	}

	@Test(priority = 1,invocationCount = 1,enabled = false)
	public void login() throws InterruptedException {
		System.out.println("Login");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.ajio.com");

		Thread.sleep(1000);
		driver.quit();
	}

}
