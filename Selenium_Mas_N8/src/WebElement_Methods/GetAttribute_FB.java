package WebElement_Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute_FB {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");

		WebElement ele = driver.findElement(By.id("email"));

		ele.sendKeys("qsp@gmail.com");
		System.out.println(ele.getAttribute("value"));
		System.out.println(ele.getDomAttribute("value"));

		Thread.sleep(3000);
		driver.quit();

	}

}
