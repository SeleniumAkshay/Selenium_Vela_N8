package WebElement_Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAriaRole {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");

		String aria = driver.findElement(By.id("pass")).getAriaRole();
		System.out.println(aria);
		
		String name = driver.findElement(By.id("email")).getAccessibleName();
		System.out.println(name);

		Thread.sleep(3000);
		driver.quit();

	}

}
