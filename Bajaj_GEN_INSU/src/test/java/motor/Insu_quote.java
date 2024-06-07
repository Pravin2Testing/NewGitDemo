package motor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Insu_quote {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("Welcome To Bajaj Insurence");
		WebDriver driver;

		//public void openURL() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		String BaseURL="https://uatcar.bajajcapitalinsurance.com/car/lead-page?token=a94cead5-d454-4d9f-9b1e-b52ea82daea1";
		driver.get(BaseURL);	
		WebElement Full_Name=driver.findElement(By.id("fullname"));
		Full_Name.sendKeys("ABC Sharma");

		WebElement Email_Id=driver.findElement(By.id("emailId"));
		Email_Id.sendKeys("abc@ducatindia.com");
		WebElement Mob_no=driver.findElement(By.id("mobileNo"));
		Mob_no.sendKeys("9076859257");

		WebElement Proceed=driver.findElement(By.xpath("//span[text()='Proceed']"));
		Proceed.click();

//		WebElement regNo=driver.findElement(By.name("regNo"));
//		regNo.sendKeys("BR-02-QKL-5505");
//		regNo.sendKeys(Keys.ENTER);
Thread.sleep(3000);
		WebElement Without_regNo=driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div/div[3]/div[3]/div[2]/button[1]/label"));
		Without_regNo.click();
	

		System.out.println("End To Bajaj Insurence");
	}

}
