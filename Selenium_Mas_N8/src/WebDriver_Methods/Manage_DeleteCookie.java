package WebDriver_Methods;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_DeleteCookie {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");

		Thread.sleep(2000);
//		driver.manage().deleteCookieNamed("fr");
//		System.out.println(driver.manage().getCookieNamed("fr"));

		driver.manage().deleteAllCookies();

		Cookie newCookie = new Cookie("Qspiders", "Selenium_N8");
		driver.manage().addCookie(newCookie);

		Set<Cookie> allCookies = driver.manage().getCookies();

		for (Cookie c : allCookies) {
			System.out.println(c);
		}

		Thread.sleep(2000);
		driver.quit();

	}

}
