package pageHofEM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HofEMPage {
    WebDriver driver;
	
	@FindBy(xpath = "//div[@class='RightAccountBar']//a[contains(@href, '/account/login')]")
	WebElement loginIcon;
	
	@FindBy(id = "CustomerEmail")
	WebElement emailField;
	
	@FindBy(id = "CustomerPassword")
	WebElement pswdField;
	
	@FindBy(xpath = "//*[@id=\"customer_login\"]/div/div[3]/input")
	WebElement signInBtn;
	
	@FindBy(xpath = "//*[@id='velaMegamenu']/nav/ul/li[1]/a[1]")
	WebElement collectionMenu;
	
	@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[1]/div/div/div/a")
	WebElement firstCollection;
	
	@FindBy(xpath="//button[contains(text(),'Sort by')]")
	WebElement sortButton;
	
	@FindBy(xpath = "//*[@id='sort-option-3']")
	WebElement thirdSortOption;
	
	@FindBy(xpath = "//button[normalize-space()='New Arrivals']")
	WebElement newArrivals;
		
	@FindBy(xpath = "(//a[contains(@aria-label,'Car Perfume | Aromatherapy')])[1]")
	WebElement newArrivalFirstItem;
	
	@FindBy(xpath = "(//button[contains(@aria-label,'Add to cart')])[2]")
	WebElement addNewArrivalToCart;
	
	@FindBy(xpath = "//a[@title='Yearly Sample Subscription']")
	WebElement yearlysampleSubMenu;
	
	@FindBy(xpath = "//div[@class='proButton']//span[@id='AddToCartText']")
	WebElement yssAddToCart;
	
	@FindBy(xpath = "//span[contains(text(),'Your Cart')]")
	WebElement yourCart;
	
	public HofEMPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String verifyHomeTitle() {
		return driver.getTitle();
	}
	
	public WebElement loginClick() {
		return loginIcon;
	}
	
	public void setValues() {		
		emailField.sendKeys("Demouserbot07@gmail.com");
		pswdField.sendKeys("123123");
	} 
	
	public void signInBtnClick() {
		signInBtn.click();
	}
	
	public String validateLogin() {
		return driver.getCurrentUrl();
	}
	
	public WebElement menuHover() {
		return collectionMenu;
	}
	
	public void chooseFirstCollection() {
		firstCollection.click();
	}
	
	public WebElement sortButtonClik() {
		return sortButton;		
	}
	
	public WebElement sortOption() {
		return thirdSortOption;
	}
	
	public void newArrivalsMenu() {
		newArrivals.click();
	}
	
	public WebElement firstNewArrival() {
		return newArrivalFirstItem;
	}
	
	public void addtocart() {
		addNewArrivalToCart.click();
	}
	
	public WebElement yearlySSmenuClick() {
		return yearlysampleSubMenu;		
	}
	
	public void yssArrtoCart() {
		yssAddToCart.click();
	}
	
	public WebElement cart() {
		return yourCart;
	}
	
}
