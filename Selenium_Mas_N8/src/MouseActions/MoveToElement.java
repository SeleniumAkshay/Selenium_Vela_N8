package MouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElement {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");

		Actions act = new Actions(driver);
//		WebElement ele = driver.findElement(By.partialLinkText("DIGITAL"));

//		act.moveToElement(ele).perform();
//		act.moveByOffset(ele.getLocation().getX(), ele.getLocation().getY()).perform();
//		act.moveToLocation(ele.getLocation().getX(), ele.getLocation().getY()).perform();

//		WebElement ele = driver.findElement(By.className("cart-label"));
//		act.moveToElement(ele).pause(2000).click().perform();
//		act.click(ele).perform();

//		WebElement textField = driver.findElement(By.id("small-searchterms"));
//		act.moveToElement(textField).click().sendKeys("Book").perform();
//		act.sendKeys(textField, "Book").perform();

		Thread.sleep(3000);
		driver.quit();

	}

}
