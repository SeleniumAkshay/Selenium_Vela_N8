package WebElement_Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");

		Dimension size = driver.findElement(By.partialLinkText("Create new account")).getSize();
		System.out.println(size);
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());

		Point loc = driver.findElement(By.partialLinkText("Create a Page")).getLocation();
		System.out.println(loc);
		System.out.println(loc.getX());
		System.out.println(loc.getY());

		Rectangle rect = driver.findElement(By.name("login")).getRect();
		System.out.println(rect);

		Thread.sleep(3000);
		driver.quit();

	}

}
