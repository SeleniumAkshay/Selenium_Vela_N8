package JSE;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.oracle.com/database/technologies/oracle-database-software-downloads.html");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele = driver.findElement(By.partialLinkText("Learn more"));
		js.executeScript("arguments[0].scrollIntoView(false);", ele);

//		js.executeScript("window.scrollTo(0,500);");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollTo(0,1000);");

//		js.executeScript("window.scrollBy(0,500);");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollBy(0,1000);");

		Thread.sleep(3000);
		driver.quit();

	}

}
