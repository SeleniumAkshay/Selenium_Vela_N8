package Popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindow {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleWindow?sublist=2");

		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Thread.sleep(2000);
		Set<String> ids = driver.getWindowHandles();
		for (String link : ids) {
			driver.switchTo().window(link);
			String title = driver.getTitle();
			if (title.contains("Phone")) {
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
				break;
			}
		}

		Thread.sleep(3000);
		driver.quit();

	}

}
