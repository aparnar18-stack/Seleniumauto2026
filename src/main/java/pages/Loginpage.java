package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
 private WebDriver driver;
 
 private By usernametextbox=By.id("Email");
 private By passwordtextbox=By.id("Password");
 private By loginbutton=By.xpath("//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/form/div[3]/button");
 
 

public Loginpage(WebDriver driver) {
	this.driver=driver; 
}

 public void enterusername(String username)
 {
	 driver.findElement(usernametextbox).clear();
	 driver.findElement(usernametextbox).sendKeys(username);
 }
 public void enterpassword(String password)
 {
	 driver.findElement(passwordtextbox).clear();
	 driver.findElement(passwordtextbox).sendKeys(password);
 }
 
 public void clicklogin()
 {
	driver.findElement(loginbutton) .click();
 }
 
 }

