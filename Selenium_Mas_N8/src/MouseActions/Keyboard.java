package MouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");

		Actions act = new Actions(driver);
		WebElement ele = driver.findElement(By.id("small-searchterms"));

//		act.sendKeys(ele, "Book").keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
//		act.sendKeys(ele, "Book" + Keys.ENTER).perform();
		act.sendKeys(ele, "Book" + Keys.ENTER).build().perform();

		Thread.sleep(3000);
		driver.quit();

	}

}
