package baseHofEM;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pageHofEM.HofEMPage;

public class BaseClassHofEM {
	public static ExtentSparkReporter reporter;
	public static ExtentTest testExt;
	public static ExtentReports extReports;
	
    public static WebDriver driver; 
    public HofEMPage pg;
    public Actions act;
    public WebDriverWait wait;
    public JavascriptExecutor js;
	
	@BeforeSuite
	public void setUp() {
		
		reporter = new ExtentSparkReporter("./Report/myReport.html");
		reporter.config().setDocumentTitle("AutomationReport");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);
		
		extReports = new ExtentReports();
		extReports.attachReporter(reporter);
		extReports.setSystemInfo("hostname", "localhost");
		extReports.setSystemInfo("os", "windows11");
		extReports.setSystemInfo("testername", "abc");
		extReports.setSystemInfo("Browser name", "Chrome");
				
		driver = new ChromeDriver();
		driver.get("https://www.houseofem5.com/");
		driver.manage().window().maximize();
		}
	
	@BeforeMethod
	public void beforeMthd(Method meth) {
		pg = new HofEMPage(driver);
		act = new Actions(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		testExt = extReports.createTest(meth.getName());
	}
	
	@AfterMethod
	public void afterMthd(ITestResult result) throws Exception{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			testExt.log(Status.FAIL, "Testcase failed is " + result.getName());
			testExt.log(Status.FAIL, "Testcase failed is " + result.getThrowable());
		}
		
		else if (result.getStatus()==ITestResult.SKIP) {
			testExt.log(Status.SKIP, "Testcase skipped is " + result.getName());
		}
		else if (result.getStatus()==ITestResult.SUCCESS) {
			testExt.log(Status.PASS, "Testcase passed is " + result.getName());
		}
	}
	
	@AfterTest
	public void tearDown() {
		extReports.flush();
		driver.quit();
	}
	
}
