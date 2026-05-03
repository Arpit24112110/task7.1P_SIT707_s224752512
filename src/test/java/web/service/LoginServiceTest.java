package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

	private void sleep(long sec) {
		try {
			Thread.sleep(sec * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private void performLogin(String username, String password, String dob, String expectedTitle) {

		System.setProperty(
			"webdriver.chrome.driver",
			"C:\\Users\\LENOVO\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe"
		);

		WebDriver driver = new ChromeDriver();

		driver.navigate().to(
			"file:///C:/Users/LENOVO/Downloads/7.1P-resources%20(1)/webservice1/pages/login.html"
		);

		sleep(2);

		WebElement usernameElement = driver.findElement(By.id("username"));
		usernameElement.clear();
		usernameElement.sendKeys(username);

		WebElement passwordElement = driver.findElement(By.id("passwd"));
		passwordElement.clear();
		passwordElement.sendKeys(password);

		WebElement dobElement = driver.findElement(By.id("dob"));
		((JavascriptExecutor) driver).executeScript(
			"arguments[0].value = arguments[1];",
			dobElement,
			dob
		);

		WebElement submitButton = driver.findElement(By.cssSelector("[type=submit]"));
		submitButton.submit();

		sleep(2);

		String title = driver.getTitle();
		System.out.println("Expected: " + expectedTitle + ", Actual: " + title);

		Assert.assertEquals(expectedTitle, title);

		driver.quit();
	}

	@Test
	public void testLoginSuccess() {
		performLogin("arpit", "arpit_pass", "2003-11-19", "success");
	}

	@Test
	public void testInvalidUsername() {
		performLogin("wrong", "arpit_pass", "2003-11-19", "fail");
	}

	@Test
	public void testInvalidPassword() {
		performLogin("arpit", "wrong_pass", "2003-11-19", "fail");
	}

	@Test
	public void testInvalidDob() {
		performLogin("arpit", "arpit_pass", "2000-01-01", "fail");
	}
}