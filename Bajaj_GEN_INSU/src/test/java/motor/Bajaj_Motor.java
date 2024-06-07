package motor;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestListener;
import org.testng.annotations.*;
import org.testng.annotations.Listeners;


@Listeners(motor.Listeners.class)
public class Bajaj_Motor implements ITestListener{
	
	WebDriver driver;
	
	@BeforeMethod
	public void BeforeMethod() {
		System.out.println("BAJAJ GENERAL IMSURENCE PROJECT");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		String BaseURL="https://partneruat.bajajcapitalinsurance.com/";
		driver.get(BaseURL);
		
		
		
	}
	
	@AfterMethod
	public void AfterMethod() {
		System.out.println("CLOSE METHOD");
		
	}
	
	@Test
	public void Login() throws InterruptedException {
		System.out.println("Login");
		Select Role = new Select(driver.findElement(By.id("ContentPlaceHolder1_ddlUserType")));
		Role.selectByVisibleText("Role: Relationship Manager");
		Thread.sleep(5000);
		
		WebElement UserName=driver.findElement(By.id("ContentPlaceHolder1_txtUserName"));
		UserName.sendKeys("157564");
		
		WebElement Password=driver.findElement(By.id("ContentPlaceHolder1_txtPassword"));
		Password.sendKeys("Test@128");
		
	}
	
	@Test
	public void TC2() throws InterruptedException {
		System.out.println("I am indide TC2 ");
		
		driver.close();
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
		Thread.sleep(10000);
		WebElement IDV_min=
				driver.findElement(By.xpath("//*[@id=\"mainContainerQuotes\"]/div[7]/div[1]/div/span/div[2]/div/div[2]/div/div[4]"));
		IDV_min.click();
		Thread.sleep(10000);
		WebElement apply=
				driver.findElement(By.xpath("//*[text()='APPLY']"));
		apply.click();
		
		//*[text()='APPLY']
		//Quotes Page
		//select insu co.
		Thread.sleep(20000);
//		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.elementToBeClickable(By.id("buy-1448")));
		
		
				WebElement select=driver.findElement(By.id("buy-1448"));
				
				Actions act1 = new Actions(driver);

				act1.moveToElement(select).click().perform();

				//select.click();

		
//		WebElement insurer=
//				//       driver.findElement(By.xpath("//*[@id='buy-1457']"));
//				driver.findElement(By.xpath("      //button[@id='buy-1457']//span[@translate='no']"));
//		insurer.click();

				Thread.sleep(4000);
				WebElement DOB= driver.findElement(By.xpath("//div[@class='react-datepicker-wrapper']/div/input"));
				DOB.click();

				Select year=new Select( driver.findElement(By.id("year_dd")));

				Thread.sleep(5000);

				year.selectByVisibleText("1978");

				Select month=new Select(driver.findElement(By.id("month_dd")));

				month.selectByVisibleText("November");

				Thread.sleep(5000);


				WebElement date=driver.findElement(By.xpath("//div[text()='15']"));
				//WebElement date=driver.findElement(By.xpath("//*[@id=\"owner\"]/div[2]/div/form/div/div[4]/div/div/div[2]/div[2]/div/div/div/div[2]/div[3]/div[4]"));

				//date.click()		;
				Actions act = new Actions(driver);

				act.moveToElement(date).click().perform();

				//		//div[@aria-label='Choose Wednesday, May 17th, 2006']

				// Gender

				WebElement G_Male=driver.findElement(By.id("index-key1"));
				G_Male.sendKeys(Keys.ENTER);
				Thread.sleep(5000);
				WebElement G_Female=driver.findElement(By.id("index-key0"));
				G_Female.click();
				Thread.sleep(5000);

				// Pan Card/ identity card
				WebElement Pan_No=driver.findElement(By.xpath("//div[@class='p-2 row']/div[6]/div/div/label[2]"));
				Pan_No.click();
				Thread.sleep(5000);

				// If Yes
				WebElement Pan_yes=driver.findElement(By.xpath("//div[@class='p-2 row']/div[6]/div/div/label[1]"));
				Pan_yes.click();
				Thread.sleep(5000);
				//Enter Pan No.
				WebElement Pan_Ent=driver.findElement(By.name("panNumber"));
				Pan_Ent.sendKeys("ARYKG5682L");

				//if pan no
				WebElement Pan_Not =driver.findElement(By.xpath("//div[@class='p-2 row']/div[6]/div/div/label[2]"));
				Pan_Not.click();
				Thread.sleep(5000);
				Select identity= new Select(driver.findElement(By.name("identity")));
				identity.selectByValue("voterId");
				WebElement VoterID=driver.findElement(By.name("voterId"));
				VoterID.sendKeys("ARYKG5682L");

				//formType
				Select Type_form= new Select(driver.findElement(By.name("formType")));
				Type_form.selectByValue("form49a");

				//Upload file
				WebElement upload=	driver.findElement(By.xpath("//label[@id='form49a']/input"));
				upload.sendKeys("C:\\Users\\pc\\eclipse-workspaceNEW2\\Bajaj_GEN_INSU\\src\\test\\resources\\img.jpeg");

				//Occupation Type

				Select Occupation= new Select(driver.findElement(By.name("occupation")));
				Occupation.selectByIndex(4);

				// Marital Status
				WebElement Single=driver.findElement(By.xpath("//label[@id='index-key20']/input"));
				Single.click();
				Thread.sleep(5000);

				WebElement Married=driver.findElement(By.id("index-key0"));
				Married.click();
				Thread.sleep(5000);

				// Address
				WebElement Address=driver.findElement(By.name("address"));
				Address.sendKeys("Retail: AIdriven recommendation engines, chatbots, "
						+ "and supply chain optimization are reshaping the retail "
						+ "landscape, offering personalized"
						+ " experiences and improving operational efficiency.");

				//PinCode
				WebElement PinCode=driver.findElement(By.name("pincode"));
				PinCode.sendKeys("201010");

				// city
				Select City= new Select(driver.findElement(By.xpath("//select[@name='city']")));
				City.selectByVisibleText("BASTI");

				driver.findElement(By.id("owner-submit")).click();

			}

			
		}







		
	


