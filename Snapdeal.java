package week5day1;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Snapdeal {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//launch browser
		ChromeOptions opt= new ChromeOptions();
		opt.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(opt);
//load url
		driver.get("https://www.snapdeal.com/");
		//maximize the window
		driver.manage().window().maximize();
		//wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//click on mens fashion
		driver.findElement(By.xpath("(//div[@class='sc-98d0cbe0-3 dXWLks'])[1]")).click();
		//go to sports shoes
		driver.findElement(By.xpath("//div[text()='Sports Shoes']")).click();
		//count of sports shoes
		WebElement shoes=driver.findElement(By.xpath("(//div[@class='child-cat-count '])[2]"));
		System.out.println(shoes.getText());
		//click on training shoes
		driver.findElement(By.xpath("//div[text()='Training Shoes']")).click();
		//sorting low to high price
		driver.findElement(By.xpath("//i[@class='sd-icon sd-icon-expand-arrow sort-arrow']")).click();
		driver.findElement(By.xpath("(//li[@class='search-li'])[1]")).click();
	//price range 500-700
        driver.findElement(By.xpath("//input[@name='fromVal']")).clear();
        driver.findElement(By.xpath("//input[@name='fromVal']")).sendKeys("500");

        driver.findElement(By.xpath("//input[@name='toVal']")).clear();
        driver.findElement(By.xpath("//input[@name='toVal']")).sendKeys("700");

        driver.findElement(By.xpath("//div[contains(@class,'price-go-arrow')]")).click();
        //mousehover on first resultant element
        Actions act=new Actions(driver);
        WebElement first=driver.findElement(By.xpath("(//p[@class='product-title'])[1]"));
        act.moveToElement(first).perform();
        Thread.sleep(2000);
        //click on quick view
        WebElement cc=driver.findElement(By.xpath("(//div[contains(text(),'Quick View')])[1]"));
        Thread.sleep(4000);
        cc.click();
        //get the text of price
        WebElement a=driver.findElement(By.xpath("//span[@class='payBlkBig']"));
        System.out.println("cost:"+a.getText());
        //get the text of discount
        WebElement b=driver.findElement(By.xpath("//span[@class='percent-desc ']"));
        System.out.println("discount:"+b.getText());
        Thread.sleep(4000);
        //close the present window
        driver.findElement(By.xpath("(//i[@class='sd-icon sd-icon-delete-sign'])[3]")).click();
        //close main window
        driver.close();
		
	}

}
