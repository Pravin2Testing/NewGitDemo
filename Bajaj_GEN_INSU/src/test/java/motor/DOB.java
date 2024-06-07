package motor;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class DOB {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;

		//public void openURL() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		String BaseURL="https://uatcar.bajajcapitalinsurance.com/car/proposal-page?enquiry_id=VlFYLVZRWC1WUkgtV0ZVLVpZRg==";
		driver.get(BaseURL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//	WebElement Popup = driver.findElement(By.xpath("//div[@class='sc-hBUXXM hYKPbZ']/span[1]/span[2]//*[local-name()='svg']//*[local-name()='path'][1]"));
		//		WebElement Popup = driver.findElement(By.xpath("//body//div[@id='root']//span//span[2]//*[name()='svg']//body//div[@id='root']//span//span[2]//*[name()='svg']//*[local-name()='path'][2]"));
		//		Popup.click();
		//		System.out.println(Popup.getText());
		//		System.out.println(Popup.getTagName());



		// Date Of Birth
		//		Thread.sleep(4000);
		//		WebElement DOB= driver.findElement(By.xpath("//div[@class='react-datepicker-wrapper']/div/input"));
		//		DOB.click();
		//		
		//		
		//		   Thread.sleep(4000);
		//		      WebElement date = driver.findElement(By.xpath("17-05-2006"));
		//		        String dateVal = "17-05-2006";
		//		        selectdateByJS(driver, date, dateVal);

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

	//	 public static void selectdateByJS(WebDriver driver, WebElement element, String dateVal)
	//     {
	//     	 JavascriptExecutor js = (JavascriptExecutor) driver;
	//     js.executeScript("arguments[0].setAttribute('value' , '"+dateVal+"');", element);
	//     }

}
