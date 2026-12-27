package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.LoggerManager;

public class BaseClass {

	protected static Properties prop;
	//protected static WebDriver driver;
	//private static ActionDriver actionDriver;
	
	private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
	private static ThreadLocal<ActionDriver> actionDriver= new ThreadLocal<>();
	
	protected ThreadLocal<SoftAssert> softAssert= ThreadLocal.withInitial(SoftAssert:: new);
	public static final Logger logger=LoggerManager.getLogger(BaseClass.class);

	
	public SoftAssert getSoftAssert() {
		return softAssert.get();
		
	}
	
	
	@BeforeSuite
	public void loadConfig() throws IOException {
		// Load the config.properties file

		prop = new Properties();
		

		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/resources/config.properties");
		prop.load(fis);
		logger.info("config.properties file loaded");
		
		//Start the extent report
		//ExtentManager.getReporter(); this has been implemented in TestListner
		
		
		
	}

	@BeforeMethod
	public synchronized void setup() throws IOException {
		
		System.out.println("Setting up Webdriver for :"+this.getClass().getSimpleName());
		lunchBrowser();
		configureBrowser();
		staticWait(3);
		logger.info("WebDriver Initilized and Browser Maximized");
		logger.trace("This is a trace message");
		logger.error("This is a error message");
		logger.debug("This is a debug message");
		logger.fatal("This is a fatal message");
		logger.warn("This is a warn message");

		/*
		//Initialize the actionDriver only once
		if(actionDriver==null)
		{
			actionDriver=new ActionDriver(driver);
			logger.info("ActionDriver instance is created");
		}
		*/
		//Initialized ActionDriver for the current thread 
		
		actionDriver.set(new ActionDriver(getDriver()));
		logger.info("ActionDriver initialized for thread: "+Thread.currentThread().getId());
		
		

	}
	private synchronized void lunchBrowser() {
		// Initialize the webdriver based on browser defined in config file

		String browser = prop.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			
			/*
			 * //driver= new ChromeDriver();
			 */
			
			//driver = new ChromeDriver();
			
			
			//ChromeOptions options= new ChromeOptions();
			//options.addArguments("--headless", "--disable-gpu", "--window-size=1920,1080");
			/*
			options.addArguments("--headless");
			options.addArguments("--disable-gpu");
			options.addArguments("--disable-notification");
			options.addArguments("--no-sandbox");
			options.addArguments("disable-dev-shm-usage");
			
			
			options.addArguments("--headless=new, getDriver().manage().window().maximize()");
			
	        options.addArguments("--window-size=1920,1080");
	        options.addArguments("--disable-dev-shm-usage");
	        options.addArguments("--no-sandbox");
	        */
			//options.addArguments("--headless=new");
			//options.addArguments("--no-sandbox");
			
			
			//driver.set(new ChromeDriver());
			//driver.set(new ChromeDriver(options));
			//ExtentManager.registerDriver(getDriver());
			//logger.info("ChromeDriver instance is created");
			
			ChromeOptions options = new ChromeOptions();
		    options.addArguments("--headless=new");
		    options.addArguments("--window-size=1920,1080");
		    // Optional if you run inside Linux/Docker/CI later:
		    // options.addArguments("--disable-dev-shm-usage");
		    // options.addArguments("--no-sandbox");

		    WebDriver chromeDriver = new ChromeDriver(options);
		    driver.set(chromeDriver);
		    ExtentManager.registerDriver(chromeDriver);
		    logger.info("ChromeDriver instance is created in headless mode");
			
			

		} else if (browser.equalsIgnoreCase("firefox")) {
			//driver = new FirefoxDriver();
			driver.set(new FirefoxDriver());
			ExtentManager.registerDriver(getDriver());
			logger.info("FirefoxDriver instance is created");
			
		} else if (browser.equalsIgnoreCase("edge")) {
			//driver = new EdgeDriver();
			driver.set(new EdgeDriver());
			ExtentManager.registerDriver(getDriver());
			logger.info("EdgeDriver instance is created");
		} else {
			throw new IllegalArgumentException("Browser Not Supported:" + browser);

		}

	}


	private void configureBrowser() {
		// implicite wait
		int impliciteWait = Integer.parseInt(prop.getProperty("implicitWait"));

		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(impliciteWait));

		// maximize browser

		//getDriver().manage().window().maximize();
		getDriver().manage().window().setSize(new Dimension(1920, 1080));
	    logger.info("Window size: " + getDriver().manage().window().getSize());
		

		// Navigate to URL
		try {
			getDriver().get(prop.getProperty("url"));
			logger.info("Window size: " + getDriver().manage().window().getSize());
		} catch (Exception e) {
			System.out.println("Failed to Navigate to the URL: "+ e.getMessage());
		}

	}



	@AfterMethod
	public synchronized void tearDown() {
		if (driver != null) {
			try {
				getDriver().quit();
			} catch (Exception e) {
				System.out.println("Unbale to quit the driver: "+e.getMessage());
			}
		}
		logger.info("WebDriver instance is closed");
		//driver=null;
		//actionDriver=null;
		driver.remove();
		actionDriver.remove();
		//ExtentManager.endTest(); This has been implemented in test listener class
		
		
	}
	/*
	//Driver getter method 
	public WebDriver getDriver()
	{
		return driver;
	}
	//Driver  setter method 
	public void setDriver(ThreadLocal<WebDriver> driver)
	{
		this.driver=driver;
		
	}
	
	
*/
	
	//Getter method for WebDriver
	
	public static WebDriver getDriver()
	{
		if(driver.get()==null)
		{
			System.out.println("WebDriver is not initialized");
			throw new IllegalStateException("WebDriver is not initialized");
		}
		return driver.get();
		
	}
	
	//getter method for ActionDriver
	public static ActionDriver getActionDriver()
	{
		if(actionDriver.get()==null)
		{
			System.out.println("ActionDriver is not initialized");
			throw new IllegalStateException("ActionDriver is not initialized");
		}
		return actionDriver.get();
		
	}
	
	//getter method for prop
	
	public static Properties getProp() {
		return prop;
		
	}
	//Static wait for pause
	public void staticWait(int seconds)
	{
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
	
	public static WebDriver getDriverOrNull() {
	    return driver.get();
	}

}
