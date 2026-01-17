package week5day1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Bigbasket {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//open browser
		ChromeOptions opt= new ChromeOptions();
		opt.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(opt);
		//load url
		driver.get("https://www.bigbasket.com/");
		//maximize window
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//click on shop by category
		driver.findElement(By.xpath("(//span[text()='Category']/ancestor::button)[2]")).click();
		Thread.sleep(5000);
		//mousehover on foodgarains,oil and masala
		WebElement mouse=driver.findElement(By.xpath("(//a[text()='Foodgrains, Oil & Masala'])[2]"));
		Actions act=new Actions(driver);
		act.moveToElement(mouse).perform();
		//mousehover on rice and rice products
		WebElement mouse1=driver.findElement(By.xpath("//a[text()='Rice & Rice Products']"));
		Actions act1=new Actions(driver);
		act1.moveToElement(mouse1).perform();
		//click on boiled and steam rice
		WebElement mouse2=driver.findElement(By.xpath("//a[text()='Boiled & Steam Rice']"));
		mouse2.click();
		Thread.sleep(4000);
		//move to tamil ponni boiled rice
		WebElement scrollDown = driver.findElement(By.xpath("//h3[text()='Tamil Ponni Boiled Rice']"));
		Actions act2=new Actions(driver);
		act2.scrollToElement(scrollDown).perform();
		driver.findElement(By.xpath("//h3[text()='Tamil Ponni Boiled Rice']")).click();
//get cost of rice
		WebElement s=driver.findElement(By.xpath("(//span[text()='₹350'])[2]"));
		System.out.println("price of rice:"+s.getText());
	
		//window handling
        Set<String> childWindow = driver.getWindowHandles();
		//convert set into list
		List<String> listWindow=new ArrayList<String>(childWindow);
		//navigate to child window
		driver.switchTo().window(listWindow.get(1));
		Thread.sleep(2000);
		//click on add
		driver.findElement(By.xpath("(//button[text()='Add to basket'])[1]")).click();
		//close current window
		driver.close();
		//close main window
		driver.quit();
	}

}
