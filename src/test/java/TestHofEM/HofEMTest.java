package TestHofEM;

import java.io.File;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import baseHofEM.BaseClassHofEM;

public class HofEMTest extends BaseClassHofEM {
	
		
	@Test(priority = 1)
	public void titleVerification() {
		String expTitle = pg.verifyHomeTitle();
		Assert.assertEquals(expTitle, "Best Body Perfume Brand for Men and Women Online in India – House of EM5");
	}
	
	@Test(priority = 2)
	public void clickLoginIcon() throws Exception {
		wait.until(ExpectedConditions.elementToBeClickable(pg.loginClick()));
		pg.loginClick().click();
		}
	
	@Test(priority = 3)
	public void userCredentials() {
		pg.setValues();
	}
	
	@Test(priority = 4)
	public void clickSignInBtn() {
		pg.signInBtnClick();
	}
	
	@Test(priority = 5)
	public void loginValidation() {
		Assert.assertEquals(pg.validateLogin(), "https://www.houseofem5.com/account");
	}
	
	@Test(priority = 6)
	public void collectionsMenuClick() {
		act.moveToElement(pg.menuHover()).perform();
		pg.chooseFirstCollection();
	}
	
	@Test(priority = 7)
	public void sortingTest() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 200);"); 
		
		wait.until(ExpectedConditions.elementToBeClickable(pg.sortButtonClik()));
		pg.sortButtonClik().click();
		wait.until(ExpectedConditions.elementToBeClickable(pg.sortOption()));
		pg.sortOption().click();
		
	}
	
	@Test(priority = 8)
	public void newArrivalItemClick() throws Exception {		
		pg.sortButtonClik().click();
		Thread.sleep(1000);
		pg.newArrivalsMenu();
		
		WebElement item = wait.until(ExpectedConditions.elementToBeClickable(pg.firstNewArrival()));

			// Scroll to the element
		    JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", item);

			act.moveToElement(item).perform();

			pg.addtocart();
			Thread.sleep(1000);
	}
	
	
	@Test(priority = 9)
	public void YearlySampleSubMenu() throws Exception {
		driver.navigate().to("https://www.houseofem5.com/");
		act.moveToElement(pg.menuHover()).perform();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);");
		wait.until(ExpectedConditions.elementToBeClickable(pg.yearlySSmenuClick()));
		pg.yearlySSmenuClick().click();
		pg.yssArrtoCart();		
		
		wait.until(ExpectedConditions.elementToBeClickable(pg.cart()));
		Thread.sleep(3000);
		File scrnShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(scrnShot, new File("./ScreenShots/CartImage.png"));
	}
	
}
