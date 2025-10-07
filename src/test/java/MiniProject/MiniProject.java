package MiniProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MiniProject {
	WebDriver driver;
	@Parameters("browser")
	
	@BeforeTest
	public void setup(String browser)
	{
		if(browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
			
		}
		else if(browser.equalsIgnoreCase("chrome")){
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		
		else {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
			
		}
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=774088017322&hvpos=&hvnetw=g&hvrand=9032333710802784622&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9040212&hvtargid=kwd-64107830&hydadcr=14452_2429115&gad_source=1");
		driver.manage().window().maximize();
	}
	

	@Test(priority=0)
	public void navi()  {
		driver.navigate().to("https://www.amazon.in/ap/register?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F_encoding%3DUTF8%26adgrpid%3D155259813593%26gad_source%3D1%26hvadid%3D774088017322%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9040212%26hvnetw%3Dg%26hvpone%3D%26hvpos%3D%26hvptwo%3D%26hvqmt%3De%26hvrand%3D9032333710802784622%26hvtargid%3Dkwd-64107830%26hydadcr%3D14452_2429115%26ref%3Dpd_sl_5szpgfto9i_e%26tag%3Dgooghydrabk1-21%26ref_%3Dnav_newcust&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
		
	}
	@Test(priority=1)
	public void mail() throws InterruptedException {
		WebElement gmail= driver.findElement(By.xpath("//input[@type='email']"));
		gmail.sendKeys("kaido369@gmail.com");
		Thread.sleep(2000);
	}
	
	@Test(priority=2)
	public void conti() throws InterruptedException {
		WebElement con= driver.findElement(By.xpath("//input[@type='submit']"));
		con.click();
		Thread.sleep(2000);
	}
	@Test(priority=3)
	public void proceed() throws InterruptedException {
		WebElement pros= driver.findElement(By.xpath("//input[@class='a-button-input']"));
		pros.click();
		Thread.sleep(2000);
	}
		
	@Test(priority=4)
	public void phone() throws InterruptedException {
		WebElement num= driver.findElement(By.xpath("//input[@id='ap_phone_number']"));
		num.sendKeys("8848656395");
		Thread.sleep(2000);
	}
	@Test(priority=5)
	public void name() throws InterruptedException {
		WebElement nam= driver.findElement(By.xpath("//input[@placeholder='First and last name']"));
		nam.sendKeys("Kaido");
		Thread.sleep(2000);
	
	}
	@Test(priority=6)
	public void password() throws InterruptedException {
		WebElement pass= driver.findElement(By.xpath("//input[@type='password']"));
		pass.sendKeys("kaido369#^(");
		Thread.sleep(2000);
	}
	
	@Test(priority=7)
	public void verify() throws InterruptedException {
		WebElement verify= driver.findElement(By.xpath("//input[@id='continue']"));
		verify.click();
		Thread.sleep(2000);
	}
	
	
	@AfterTest
	public void close() {
		driver.close();
		
	}
	
}
