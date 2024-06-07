package motor;

import java.io.File;
import java.time.Duration;
import java.util.Set;
import java.util.Iterator;


//import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
//import org.openqa.selenium.io.FileHandler;



public class Login {
	public static void main(String[] args) throws InterruptedException {
//	@Test
//	public void Motor() throws InterruptedException {
//	

	WebDriver driver;
	
	//public void openURL() {
	driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		//String BaseURL="https://partneruat.bajajcapitalinsurance.com/";
		String BaseURL="https://uatdashboard.bajajcapitalinsurance.com/employee/products";
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(BaseURL);
		
		Select Role = new Select(driver.findElement(By.id("ContentPlaceHolder1_ddlUserType")));
		Role.selectByVisibleText("Role: Relationship Manager");
		Thread.sleep(5000);
		
		WebElement UserName=driver.findElement(By.id("ContentPlaceHolder1_txtUserName"));
		UserName.sendKeys("157564");
		
		WebElement Password=driver.findElement(By.id("ContentPlaceHolder1_txtPassword"));
		Password.sendKeys("Test@128");
		
		
		
		
		
		/*
		// Capcha Code
		Thread.sleep(5000);

		// File src=driver.findElement(By.id("“captchaImg")).getScreenshotAs(OutputType. FILE) ;
		File src=driver.findElement(By.xpath("//*[@id='form1']/div[3]/div/div[5]/div/img")).getScreenshotAs(OutputType.FILE) ;
		String path=System.getProperty("user.dir")+"screenshots/captcha. png";

		FileHandler.copy(src, new File(path));
		ITesseract image=new Tesseract();
		String imageText=image.doOCR(new File(path));

		System.out.println(imageText) ;
		
		WebElement Enter_Capcha =driver.findElement(By.xpath("//ul[@id='side-menu']/li[2]/a/span/span"));
		SellNow.sendKeys("imageText");
		*/
		
		WebElement Login=driver.findElement(By.id("ContentPlaceHolder1_BtnPartnerLogin"));
		Login.click();
		
//Next Page
		Thread.sleep(4000);
		WebElement SellNow=driver.findElement(By.xpath("//ul[@id='side-menu']/li[2]/a/span/span"));
		SellNow.click();
		
		WebElement CarInsu=driver.findElement(By.xpath("//p[text()='Car Insurance']"));
		CarInsu.click();
		Thread.sleep(4000);
		WebElement Skip=driver.findElement(By.id("btn_skip"));
		Skip.click();
		Thread.sleep(4000);
		// move on child page Insurance quotes
		
		 Set<String> handle =driver.getWindowHandles();
	        Iterator<String> Ite = handle.iterator();
	        String parentwindowsid = Ite.next();
	        System.out.println("parentwindowsid id is --->" +parentwindowsid);

	        String childtwindowsid = Ite.next();
	        System.out.println("Childtwindowsid id is --->" +childtwindowsid);
	         driver.switchTo().window(childtwindowsid);
	         
	         WebElement Full_Name=driver.findElement(By.id("fullname"));
	         Full_Name.sendKeys("ABC Sharma");
	         
	         WebElement Email_Id=driver.findElement(By.id("emailId"));
	         Email_Id.sendKeys("abc@ducatindia.com");
	         WebElement Mob_no=driver.findElement(By.id("mobileNo"));
	         Mob_no.sendKeys("9076859257");
	         
	         WebElement Proceed=driver.findElement(By.xpath("//span[text()='Proceed']"));
	         Proceed.click();
	         // Registration No.
	     	Thread.sleep(4000);
	         WebElement Reg_no= driver.findElement(By.xpath("//input[@placeholder='Enter Registration No. (MH-04-AR-7070)']"));
	         Reg_no.sendKeys("br02q5505");
	         Thread.sleep(4000);
	         WebElement Proceed2= driver.findElement(By.xpath("//button[text()='Proceed']"));
	         Proceed2.click();
	         
	         //Select the Brand of Vehicle
	         Thread.sleep(4000);
	         WebElement Brand= driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div/div[2]/div[3]/div[2]/div[1]/div[8]/div/div/div/div"));
	         Brand.click();
	     
	         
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
	         
	       //Select the Vehicle Registration Year 
	         Thread.sleep(4000);
	         WebElement reg_year=
	        driver.findElement(By.xpath("//div[text()='2023']"));
	         reg_year.click();
	     
	         // Select Previous OD Policy Expiration Date
	         Thread.sleep(4000);
	         WebElement Ex_date
	         =driver.findElement(By.xpath("Select Previous OD Policy Expiration Date"));
	         Ex_date.click();
}}			
