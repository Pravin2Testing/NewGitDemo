package motor;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Selectthebrand {

public static void main(String[] args) throws InterruptedException {
// TODO Auto-generated method stub
WebDriver driver;
driver=new ChromeDriver();
driver.manage().window().maximize();
        String page3="https://dev.bajajcapitalinsurance.com/general-insurance/car/vehicle-details?enquiry_id=V0ZVLVpZRi1WUVgtV0ZVLVZRWA==";
driver.get(page3);

Thread.sleep(5000);
String Landingpage =driver.getTitle();
 System.out.println(Landingpage);
 WebElement xyz=driver.findElement(By.xpath("(//*[@class='form-group-input'])[5]"));
xyz.click();
Thread.sleep(5000);
String afterLandingpage =driver.getTitle();
System.out.println(afterLandingpage);

 WebElement model=driver.findElement(By.xpath("//*[@class='sc-dSIIpw dKmBau w-100 mx-auto my-2']/div[text()='CRETA']"));
 model.click();
 Thread.sleep(1000);
 
 String afterthatLandingpage =driver.getTitle();
 System.out.println(afterthatLandingpage);
 Thread.sleep(2000);
 
 WebElement fueltype=driver.findElement(By.xpath("//*[@class='sc-ktPPKK ejtiNW']"));
 fueltype.click();
 Thread.sleep(2000);
 
 String afterthatoneLandingpage =driver.getTitle();
 System.out.println(afterthatoneLandingpage);
 
 WebElement variant=driver.findElement(By.xpath("//*[text()='1.4 S PLUS TURBO DCT - 1353CC']"));
 variant.click();
 Thread.sleep(2000);
 
 String afterthatoneandLandingpage =driver.getTitle();
 System.out.println(afterthatoneandLandingpage);
 
 WebElement rto=driver.findElement(By.xpath("//*[@class='m-1 btn btn-danger btn-sm']"));
 rto.click();
 Thread.sleep(2000);
 
 String afterthatoneandtwoLandingpage =driver.getTitle();
 System.out.println(afterthatoneandtwoLandingpage);
 
 WebElement bundledpolicy=driver.findElement(By.xpath("//*[@class='sc-eyvILC bjAVRi comprehensive_tab']"));
 bundledpolicy.click();
 Thread.sleep(2000);
 
 String afterthatonethreeLandingpage =driver.getTitle();
 System.out.println(afterthatonethreeLandingpage);
 //WebElement scroolbutton =driver.findElement(By.xpath("//*[@style='position: relative; min-height: 100%; top: 0px; height: auto; overflow-y: auto;']"));
 //scroolbutton.click();
 Thread.sleep(5000);
 //String scroll =driver.getTitle();
 
// System.out.println(scroll);
 //driver.findElement(By.xpath(");  
 //String buy-818 =driver.getTitle();
 //WebElement exwait=new WebDriverWait(driver,Duration.ofSeconds(600)).until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class='sc-bwGlVi fVJYur']/div[2]/div[2]/button/div/span[text()='₹ 27,838']")));
 WebElement BUYNOW = driver.findElement(By.xpath("//*[@class='quoteConatinerCards col-lg-9 col-md-12']/div/div[1]/div/div[3]/div[2]/div[2]"));
 BUYNOW.click();
 System.out.println("BUY NOW");
 //WebElement dob=driver.findElement(By.xpath("//div[@class='react-datepicker__input-container']/input[@name='dob']"));
 //dob.click();
 WebElement dob=driver.findElement(By.xpath("//*[@aria-label='Choose Sunday, December 25th, 1977']"));
 dob.click();
 
 //WebElement dateBox=driver.findElement(By.xpath("//*[@text()='dob'"));
  //dateBox.sendKeys("25121977");
  //Select year=new Select (driver.findElement(By.xpath("//*[@class='date-header']")));
 //year.selectByValue("1976");
 // dateBox.click();
//dateBox.sendKeys(Keys.TAB);
 
 
  //Select Calendar= new Select(driver.findElement(By.xpath("//*[@class='sc-AHTeh bZjlry']//select[1]")));
 
 
 List <WebElement> allDates =  driver.findElements(By.xpath("//div[@class ='react-datepicker']/div/div[2]/div"));
 int a= allDates.size();
System.out.println("all dates  : " + a);
for(WebElement Date: allDates) {
String date=Date.getText();
System.out.println("Date Present  : " + date);
WebElement date1=driver.findElement(By.xpath("//*[@id='owner']/div[2]/div/form/div/div[4]/div/div/div[2]/div[2]/div/div/div/div[2]/div[5]/div[1]"));
date1.getText();
 if(  date.equals(date1)  ) {
    date1.click();
 }
}}
 