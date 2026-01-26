package seleniumbasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HandlingActions extends Base {
	public void verifyRightClick() {
		WebElement rightClick=driver.findElement(By.xpath("//a[@id='others']"));
		Actions actions=new Actions(driver);
		actions.contextClick(rightClick).build().perform();
	}
	
	public void verifyMouseHover() {
		WebElement rightClick=driver.findElement(By.xpath("//a[@id='others']"));
		Actions actions=new Actions(driver);
		actions.moveToElement(rightClick).build().perform();
	}
	
	public void verifyDragAndDrop() {
		driver.navigate().to("https://demoqa.com/droppable");
		WebElement drag=driver.findElement(By.id("draggable"));
		WebElement drop=driver.findElement(By.id("droppable"));
		Actions action=new Actions(driver);
		action.dragAndDrop(drag, drop).build().perform();
	}
	
	public void verifyKeyBoardAction() throws AWTException {
		Robot robot=new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_T);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_T);
	}
	
	


	public static void main(String[] args) {
		HandlingActions actions = new HandlingActions();
		actions.intialiseBrowser();
		//actions.verifyRightClick();
		//actions.verifyMouseHover();
		actions.verifyDragAndDrop();

	}
        
	}

}
