package motor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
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
		//Select the Brand of Vehicle
		Thread.sleep(4000);
		WebElement Brand= driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div/div[2]/div[3]/div[2]/div[1]/div[8]/div/div/div/div"));
		Brand.click();
		//*[@id="root"]/div/div[1]/div/div[2]/div[3]/div[2]/div[1]/div[8]/div/div/div/div/img

		//Select the Model of Vehicle
		Thread.sleep(4000);
		WebElement Model= driver.findElement(By.xpath("//div[text()='DZIRE']"));
		Model.click();

		//Select the Fuel type of Vehicle
		Thread.sleep(4000);
		WebElement Fuel_type= driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div/div[2]/div[3]/div[2]/form/div/div[3]/div/div/div/div"));
		Fuel_type.click();

		//Select the Variant of Vehicle
		Thread.sleep(4000);
		WebElement Variant= driver.findElement(By.xpath("//div[text()='VXI CNG - 1197CC']"));
		Variant.click();

		//Enter RTO Details
		Thread.sleep(4000);
		WebElement RTO_Reg= driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div/div[2]/div[3]/div[2]/div/form/div[1]/div[1]/div/div/button"));
		RTO_Reg.click();

		WebElement RTO_office= driver.findElement(By.xpath("//*[text()='DL-07']"));
		RTO_office.click();


		//Select the Vehicle Registration Year 
		Thread.sleep(4000);
		WebElement reg_year=
				driver.findElement(By.xpath("//div[text()='2023']"));
		reg_year.click();


		//select insu co.
//		WebElement select=driver.findElement(By.id("buy-1448"));
//		select.click();


		// Select Previous OD Policy Expiration Date
		
//        Thread.sleep(4000);
//      WebElement date = driver.findElement(By.xpath("03-07-2024"));
//        String dateVal = "03-07-2024";
//
//        selectdateByJS(driver, date, dateVal);
		WebElement donot_know =driver.findElement(By.xpath("//div[@id='whole']/div[1]/div/div/div/div"));
		donot_know.click();
        
        
		// Chose IDV
		Thread.sleep(10000);
	
		WebElement IDV=
				driver.findElement(By.xpath("//div[text()='Choose your IDV']"));
		IDV.click();
		WebElement IDV_min=
				driver.findElement(By.xpath("//*[@id=\"mainContainerQuotes\"]/div[7]/div[1]/div/span/div[2]/div/div[2]/div/div[4]"));
		IDV_min.click();
		WebElement apply=
				driver.findElement(By.xpath("//*[text()='APPLY']"));
		apply.click();
		
		//*[text()='APPLY']
		//Quotes Page
		//select insu co.
		Thread.sleep(20000);
				WebElement select=driver.findElement(By.id("buy-1448"));
				select.click();

		
//		WebElement insurer=
//				//       driver.findElement(By.xpath("//*[@id='buy-1457']"));
//				driver.findElement(By.xpath("      //button[@id='buy-1457']//span[@translate='no']"));
//		insurer.click();

	}

	public static void selectdateByJS(WebDriver driver, WebElement element, String dateVal)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value' , '"+dateVal+"');", element);
	}


}


// Select Previous OD Policy Expiration Date
//        Thread.sleep(4000);
//      WebElement date = driver.findElement(By.xpath("03-07-2024"));
//        String dateVal = "03-07-2024";
//
//        selectdateByJS(driver, date, dateVal);