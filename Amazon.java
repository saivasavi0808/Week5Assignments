package week5day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Amazon {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions opt= new ChromeOptions();
		opt.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(opt);
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//click on continuing
		//driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		//sendkeys to searchbar
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("oneplus 9 pro");
		//click on search
		driver.findElement(By.xpath("(//div[@class='nav-right'])[1]")).click();
		//get cost of first element
		WebElement s=driver.findElement(By.xpath("(//span[@class='a-price-whole'])[1]"));
		Thread.sleep(1000);
		System.out.println(s.getText());
		//get text of people review
		WebElement s2=driver.findElement(By.xpath("(//span[text()='(83)'])[1]"));
		Thread.sleep(1000);
		System.out.println(s2.getText());
		//click on first link
		driver.findElement(By.xpath("(//span[@class='a-truncate-cut'])[2]")).click();
		//move to add to cart and click on it
		WebElement scrollDown = driver.findElement(By.xpath("(//span[text()='Redmi'])[1]"));
		Actions act2=new Actions(driver);
		Thread.sleep(3000);
		act2.scrollToElement(scrollDown).perform();
		driver.findElement(By.xpath("(//span[@id='submit.add-to-cart'])[2]")).click();
		//get text of subtotal of addcart
		WebElement s3=driver.findElement(By.xpath("(//span[text()='1'])[2]"));
		System.out.println(s3.getText());
		//close current window
		driver.close();
		

	}

}


