package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdown extends Base {
public void verifyDropdown() {
	driver.navigate().to("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
	WebElement dropdown1 = driver.findElement(By.id("dropdowm-menu-1"));
	
	//object creation for predefined class 'select'
	Select select = new Select(dropdown1);
	
	//select by Index value
	//select.selectByIndex(2);
	
	//select by value
	//select.selectByValue("c#");
	
	//select by visible text
	select.selectByVisibleText("SQL");
}
public void  verifyCheckbox() {
	driver.navigate().to("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
	WebElement checkbox = driver.findElement(By.xpath("//input[@value='option-1']"));
	checkbox.click();
	System.out.println(checkbox.isSelected());
	//checkbox.click();
}

public void Radiobutton() {
	driver.navigate().to("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
	WebElement radio = driver.findElement(By.xpath("//input[@value='orange']"));
	radio.click();
	
	WebElement radio1 = driver.findElement(By.xpath("//input[@value='blue']"));
	radio1.click();
}
	
   public static void main(String[] args) {
		HandlingDropdown drop = new HandlingDropdown();
		drop.intialiseBrowser();
		//drop.verifyDropdown();
		drop.verifyCheckbox();
		//drop.verifyRadioButton();

	}

}
