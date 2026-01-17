package week5day1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WinHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions opt= new ChromeOptions();
		opt.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(opt);
		driver.get("http://leaftaps.com/opentaps/control/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//enter username
		driver.findElement(By.id("username")).sendKeys("DemoSalesManager");
		//enter password
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		//click login
		driver.findElement(By.className("decorativeSubmit")).click();
		//click CRMSFA link
		driver.findElement(By.partialLinkText("CRM")).click();
		//click on contacts
		driver.findElement(By.partialLinkText("Contacts")).click();
		//click on merge contacts
		driver.findElement(By.partialLinkText("Merge Contacts")).click();
		//click on widget from contacts
		driver.findElement(By.xpath("(//input[@name='partyIdFrom']/following::img)[1]")).click();
		Thread.sleep(3000);
		//window handling
		Set<String> childWindow = driver.getWindowHandles();
		//convert set into list
		List<String> listWindow=new ArrayList<String>(childWindow);
		//navigate to child window
		driver.switchTo().window(listWindow.get(1));
		//click on first resultant contact
		driver.findElement(By.xpath("//a[text()='DemoCustomer']")).click();
		Thread.sleep(3000);
		//switch to parent window
		driver.switchTo().window(listWindow.get(0));
		//click on widget to contacts
		driver.findElement(By.xpath("(//input[@name='partyIdFrom']/following::img)[2]")).click();
		//window handling
		Set<String> child = driver.getWindowHandles();
		//convert set into list
		List<String> list=new ArrayList<String>(child);
		driver.switchTo().window(list.get(1));
		//click on second resultant contact
		driver.findElement(By.xpath("//a[text()='DemoLBCust']")).click();
		//switch to main window
		driver.switchTo().window(list.get(0));
		//click on merge
		driver.findElement(By.xpath("//a[text()='Merge']")).click();
		Thread.sleep(3000);
		//accept the alert
		Alert alert = driver.switchTo().alert();
		alert.accept();
		Thread.sleep(3000);
		//get title
		System.out.println(driver.getTitle());
	}

}