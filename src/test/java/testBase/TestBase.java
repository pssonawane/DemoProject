package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class TestBase {

	public static WebDriver driver;
	public Properties p;
	
	@BeforeClass(groups= {"Sanity", "Regression", "Master", "DataDriven"})
	@Parameters("browser")
	public void setUp(String br) throws InterruptedException, IOException {
		
		//Loading config.properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		switch(br.toLowerCase()) {
		case "chrome": driver= new ChromeDriver(); break;
		case "edge": driver = new EdgeDriver();break;
		default: System.out.println("No match with browser"); return;
		}
		
//		driver= new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.get(p.getProperty("appurl"));
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		Thread.sleep(60000);
	}
	
	@AfterClass(groups= {"Sanity", "Regression", "Master", "DataDriven"})
	public void tearDown() {
		driver.quit();
	}
	
	public String randomString() {
		String gererateString = RandomStringUtils.randomAlphabetic(6);
		return gererateString;
	}
	
	public String randomNumber() {
		String generateNumber = RandomStringUtils.randomNumeric(6);
		return generateNumber;
	}
	
	public String randomAlphaNumberic() {
		String gererateString = RandomStringUtils.randomAlphabetic(5);
		String generateNumber = RandomStringUtils.randomNumeric(3);
		return gererateString+"@"+generateNumber;
	}
	
	public String captureScreen(String tcname) {
		
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+tcname+"_"+timeStamp+".png";
		File targetFile = new File(targetFilePath);
		
		sourcefile.renameTo(targetFile);
		
		return targetFilePath;
	}
}
