import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;

public class SelfIntroduction {

	public static void main(String[] args) {
//	    System.setProperty("webdriver.chrome.driver","/Users/DELL/Downloads/chromedriver.exe");
//		System.setProperty("webdriver.gecko.driver","/Users/DELL/Downloads/geckodriver.exe");
		System.setProperty("webdriver.edge.driver","/Users/DELL/Downloads/msedgedriver.exe");

//		WebDriver driver = new ChromeDriver();
//		WebDriver driver = new FirefoxDriver();
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com");		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.close();
//		driver.quit();

	}
}
