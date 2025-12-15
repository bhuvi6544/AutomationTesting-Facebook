package paged;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	WebDriver driver;
	WebDriverWait wait;
	// Locators
	By newAcount = By.xpath("//a[@data-testid=\"open-registration-form-button\"]");
	By firstName = By.xpath("//input[@name='firstname']");
	By secondName = By.xpath("//input[@name='lastname']");
	By Male = By.xpath("//input[@name='sex' and @value='2']");
	By Female = By.xpath("//input[@name='sex' and @value='1']");
	By Custom = By.xpath("//input[@name='sex' and @value='-1']");
	By Phoneorgmail = By.name("reg_email__");
	By Password = By.id("password_step_input");

	// Constructor
	public LoginPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	public void clickLogin() {
		wait.until(ExpectedConditions.elementToBeClickable(newAcount)).click();
	}

	public void firstname(String s) {
		driver.findElement(firstName).sendKeys(s);
	}

	public void secondname(String s2) {
		driver.findElement(secondName).sendKeys(s2);
	}

	public void day(String d) {
		WebElement day = driver.findElement(By.id("day"));
		Select select = new Select(day);
		select.selectByValue(d);
	}

	public void month(int m) {
		WebElement month = driver.findElement(By.id("month"));
		Select select = new Select(month);
		select.selectByIndex(m - 1);
	}

	public void year(String y) {
		WebElement year = driver.findElement(By.id("year"));
		Select select = new Select(year);
		select.selectByValue(y);
	}

	public void gender(String g) {
		if (g.equalsIgnoreCase("male")) {
			driver.findElement(Male).click();
		} else if (g.equalsIgnoreCase("female")) {
			driver.findElement(Female).click();
		} else {
			driver.findElement(Custom).click();

			WebElement custom = driver.findElement(By.name("preferred_pronoun"));
			Select select = new Select(custom);
			select.selectByIndex(3);
		}
	}

	public void phoneorgmail(String p) {
		driver.findElement(Phoneorgmail).sendKeys(p);
	}

	public void password(String pw) {
		driver.findElement(Password).sendKeys(pw);
	}

}
