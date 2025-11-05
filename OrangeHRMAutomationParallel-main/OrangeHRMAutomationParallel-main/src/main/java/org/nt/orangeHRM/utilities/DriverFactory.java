package org.nt.orangeHRM.utilities;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;


public class DriverFactory {

	protected static ThreadLocal<WebDriver> threadLocal = new ThreadLocal<>();
	//private static volatile DriverFactory instance;

	//private DriverFactory(){}

	@Parameters({"browser"})
	@BeforeMethod
	public synchronized void setDriver(String browser) {
		threadLocal.set(BrowserFactory.createWebDriverInstance(browser));
	}

	/*public static DriverFactory getInstance(){
		if(instance==null) {
			synchronized (DriverFactory.class) {
				if (instance == null) {
					instance = new DriverFactory();
				}
			}
		}
		return instance;
	}*/
	public static WebDriver getDriver(){
		return threadLocal.get();
	}

	@AfterMethod
	public synchronized void closeBrowser() {
		if(getDriver()!=null){
			getDriver().quit();
		}
		threadLocal.remove();
	}

}
