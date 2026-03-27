package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("file:///C:/Users/Akshay%20Seeram/Desktop/New%20folder/MultipleSelect.html");

		WebElement car = driver.findElement(By.id("cars"));
		Select sel = new Select(car);
		sel.selectByValue("thar");
		sel.selectByIndex(1);

		List<WebElement> all = sel.getOptions();
		for (WebElement eles : all) {
			System.out.println(eles.getText());
		}

		System.out.println();
		List<WebElement> allSel = sel.getAllSelectedOptions();
		for (WebElement ele : allSel) {
			System.out.println(ele.getText());
		}
		System.out.println();
		System.out.println(sel.getFirstSelectedOption().getText());
		System.out.println();

		System.out.println(sel.isMultiple());

//		sel.deselectByVisibleText("Thar");
		sel.deselectAll();

		Thread.sleep(3000);
		driver.quit();

	}

}
