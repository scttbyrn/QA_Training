package appiumSetup;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseNativeApp {

	public  UiAutomator2Options options;
	public  AndroidDriver driver;
	public  AppiumDriverLocalService service;


	@Test
	public void NativeApp() throws MalformedURLException, URISyntaxException {

		/*Setup uiAutomator2*/
		options = new UiAutomator2Options();
		options.setDeviceName("TestAppiumGPTT");
		options.setApp("C://Users//scottbyron.escueta//eclipse-workspace//AppiumSetup//src//test//resources//Apk//app-dev-release.apk"); //nativeApp
		driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		
		driver.quit();

	}



}
