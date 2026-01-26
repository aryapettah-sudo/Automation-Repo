package seleniumbasics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandlingAlerts extends Base {
	public void verifySimpleAlert() {
		driver.navigate().to("http://demoqa.com/alerts");
		WebElement SimpleAlert=driver.findElement(By.xpath("//button[@id='alertButton']"));
		SimpleAlert.click();
		Alert a1=driver.switchTo().alert();
		a1.accept();
	}
	public void verifyConfirmAlert() {
		driver.navigate().to("http://demoqa.com/alerts");
		WebElement confirmAlert=driver.findElement(By.id("confirmButton"));
		confirmAlert.click();
		Alert a1=driver.switchTo().alert();
		//a1.accept();
		a1.dismiss();
	}
	
	public void verifyPromptAlert() {
		driver.navigate().to("http://demoqa.com/alerts");
		WebElement promptAlert=driver.findElement(By.xpath("//button[id='promptButton']"));
		promptAlert.click();
		Alert a1=driver.switchTo().alert();
		a1.sendKeys("test message");
		a1.accept();
	}

	public static void main(String[] args) {
		HandlingAlerts simple = new HandlingAlerts();
		simple.intialiseBrowser();
		//simple.verifySimpleAlert();
		//simple.verifyConfirmAlert();
		simple.verifyPromptAlert();
		

	}

}
