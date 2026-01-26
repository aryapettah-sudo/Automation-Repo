package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandlingWebElementCommands extends Base {
public void verifyWebElement() {	
	driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
	WebElement messageBox=driver.findElement(By.xpath("//input[@id='single-input-field']"));
	messageBox.sendKeys("test message");
	WebElement showmsgButton=driver.findElement(By.xpath("//button[@id='button-one']"));
	showmsgButton.click();
	WebElement textMessage=driver.findElement(By.xpath("//div[@id='message-one']"));
	System.out.print(textMessage.getText());
	messageBox.clear();
	System.out.println(showmsgButton.getCssValue("background-colour"));
	
}
	
	public static void main(String[] args) {
		HandlingWebElementCommands webelement = new HandlingWebElementCommands();
		webelement.intialiseBrowser();
		webelement.verifyWebElement();

	}

}
