package testCases;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.compress.harmony.pack200.NewAttribute;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {
	
public static WebDriver driver;
public Logger logger;
public Properties p;
	
	@SuppressWarnings("deprecation")
	@BeforeClass(groups = {"sanity" , "Regression" ,"Master" })
	@Parameters({"os" , "browser"})
	public void setup(String os, String br) throws IOException {
		
		
		//Load config file
		FileReader file=new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
	
		logger=LogManager.getLogger(this.getClass());
		
		if (p.getProperty("excution_env").equalsIgnoreCase("remote")) 
		{
			DesiredCapabilities capabilities=new DesiredCapabilities();
			
			//os
			if (os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN11);
				
			}
			else if (os.equalsIgnoreCase("Linux")) 
			{
				capabilities.setPlatform(Platform.LINUX);
			}
			
			else if (os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);

			}else
			{
			  
				System.out.println("no matching outs");
				return;
				
			}
			
			//browser
			switch (br.toLowerCase()) {
			case "chrome": capabilities.setBrowserName("chrome"); break;
			case "edge": capabilities.setBrowserName("chrome"); break;
			default:System.out.println("no matching browser"); ; break;
			}
	
			driver=new RemoteWebDriver(new URL("http://10.68.217.28:4444/ui/"),capabilities);//http://localhost:4444/wd/hu
			
		}
		
		if (p.getProperty("excution_env").equalsIgnoreCase("local")) 
		{
			
			switch (br.toLowerCase()) {
			case "chrome": driver=new ChromeDriver(); 	break;
			case "edge": driver=new EdgeDriver(); 	    break;
			case "firefox": driver=new FirefoxDriver(); break;
			default:System.out.println("Invalid browser name.."); return;
			}
			
		}
		
		
		
		
		
		
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appurl"));
		driver.manage().window().maximize();
		
	}
	
	@AfterClass(groups = {"sanity" , "Regression" ,"Master" })
	public void tearDown() {
			driver.quit();
		}
	
	
	public String randomString()
	{
	
		@SuppressWarnings("deprecation")
		String generatedstring =RandomStringUtils.randomAlphabetic(5);
		return generatedstring;
	}
	
	public String randomNumber()
	{
		@SuppressWarnings("deprecation")
		String generatednumber =RandomStringUtils.randomNumeric(10);
		return generatednumber;
	}
	
	public String randomAlphaNumeric() {
		
		@SuppressWarnings("deprecation")
		String generatedstring =RandomStringUtils.randomAlphabetic(5);
		@SuppressWarnings("deprecation")
		String generatednumber =RandomStringUtils.randomNumeric(10);
		return (generatedstring+"@"+generatednumber);
	}
	
	public String captureScreen(String tname) throws IOException {
		
		String timestamp =new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
		File SourceFile =takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname +"_" + timestamp + ".png";
		File targetFile=new File(targetFilePath);
		
		SourceFile.renameTo(targetFile);
		
		return targetFilePath;
		
		
	}

}
