package Framework;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import PomClass.Login;

public class OrangeHRM {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		//common data
		FileInputStream fis = new FileInputStream("./src/test/resources/commonData.properties"); //Java Represention physical file
		
		Properties p = new Properties();
		//load
		p.load(fis);
		//read
		String BROWSER = p.getProperty("browser");
		String URL = p.getProperty("url");
		String USERNAME = p.getProperty("username");
		String PASSWORD = p.getProperty("password");
		
		//read changing data 
		FileInputStream fis2 = new FileInputStream("./src/test/resources/ScriptingData.xlsx");
		
		Workbook wb= WorkbookFactory.create(fis2);
		String FIRSTNAME= wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		
		
		
		WebDriver driver = null;
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		if(BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		if(BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		
		
		driver.manage().window().maximize();
		driver.get(URL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//reading WebElement
		Login l = new Login(driver);
		l.getUn().sendKeys(USERNAME);
		System.out.println("located");
		l.getPass().sendKeys(PASSWORD);
		System.out.println("located");
		l.getLog().click();
	
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[text() = 'PIM']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class = 'oxd-icon bi-plus oxd-button-icon']")).click();
		driver.findElement(By.name("firstName")).click();
		driver.findElement(By.name("firstName")).sendKeys(FIRSTNAME);
		driver.findElement(By.name("middleName")).sendKeys("Santosh");
		driver.findElement(By.name("lastName")).sendKeys("Rathod");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		
		


	}

}
