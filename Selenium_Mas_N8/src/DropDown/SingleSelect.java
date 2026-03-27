package DropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelect {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		WebElement month = driver.findElement(By.id("month"));
		Select sel = new Select(month);
		sel.selectByIndex(4);
		sel.selectByValue("10");
		sel.selectByVisibleText("Mar");

		sel.getWrappedElement().click();
		sel.getWrappedElement().sendKeys("Jul");
		System.out.println(sel.getWrappedElement().getText());

//		sel.deselectByIndex(2);

		Thread.sleep(3000);
		driver.quit();

	}

}
