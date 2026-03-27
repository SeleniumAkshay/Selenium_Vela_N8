package WebElement_Methods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");

		List<WebElement> links = driver.findElements(By.tagName("a"));
		int size = links.size();
		System.out.println(size);

		for (int i = 0; i < size; i++) {

//			String href = links.get(i).getAttribute("href");
//			String href = links.get(i).getDomProperty("href");
			String href = links.get(i).getDomAttribute("href");
			System.out.println(href);

		}

		Thread.sleep(3000);
		driver.quit();

	}

}
