package WebDriver_Methods;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_Cookies {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");

		System.out.println(driver.manage().getCookieNamed("fr"));

		System.out.println();
		Thread.sleep(2000);
		Set<Cookie> allCookies = driver.manage().getCookies();

		for (Cookie c : allCookies) {
			System.out.println(c);
		}

		Thread.sleep(2000);
		driver.quit();

	}

}
