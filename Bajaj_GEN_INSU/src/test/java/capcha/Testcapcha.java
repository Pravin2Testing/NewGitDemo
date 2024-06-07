package capcha;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class Testcapcha {

	public static void main(String[] args) throws InterruptedException, IOException, TesseractException {
		WebDriver driver;
		
		//public void openURL() {
			driver=new EdgeDriver();
			driver.manage().window().maximize();
			
			String BaseURL="https://partneruat.bajajcapitalinsurance.com/";
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get(BaseURL);
			
			Select Role = new Select(driver.findElement(By.id("ContentPlaceHolder1_ddlUserType")));
			Role.selectByVisibleText("Role: Relationship Manager");
			Thread.sleep(5000);
			
			WebElement UserName=driver.findElement(By.id("ContentPlaceHolder1_txtUserName"));
			UserName.sendKeys("157564");
			
			WebElement Password=driver.findElement(By.id("ContentPlaceHolder1_txtPassword"));
			Password.sendKeys("Test@127");
			
			
			
			
			
			
			// Capcha Code
			Thread.sleep(5000);

			// File src=driver.findElement(By.id("“captchaImg")).getScreenshotAs(OutputType. FILE) ;
			File src=driver.findElement(By.xpath("//*[@id='form1']/div[3]/div/div[5]/div/img")).getScreenshotAs(OutputType.FILE) ;
			String path="C:\\Users\\pc\\eclipse-workspaceNEW2\\Bajaj_GEN_INSU\\CI\\captcha12222.png";
 
			FileHandler.copy(src, new File(path));
			ITesseract image=new Tesseract();
			
			
			String imageText=image.doOCR(new File(path));

			System.out.println(imageText) ;
			
			WebElement Enter_Capcha =driver.findElement(By.xpath("//ul[@id='side-menu']/li[2]/a/span/span"));
			Enter_Capcha.sendKeys("imageText");
			
			
			WebElement Login=driver.findElement(By.id("ContentPlaceHolder1_BtnPartnerLogin"));
			Login.click();
			

	}
 
}
