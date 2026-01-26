package seleniumbasics;

public class HandlingBrowserCommand  extends Base{
	public void verifyBrowserCommands()
	{
		String title= driver.getTitle();
		System.out.println(title);
		String url=driver.getCurrentUrl();
		System.out.println(url);
		String sourcecode=driver.getPageSource();
		System.out.println(sourcecode);
		String handleid=driver.getWindowHandle();
		System.out.println(handleid);
	}
public void verifyNavigationCommand()
{
	driver.navigate().to("https://www.flipkart.com/");
	driver.navigate().back();
	driver.navigate().forward();
	driver.navigate().refresh();
}
	public static void main(String[] args) {
		HandlingBrowserCommand browser= new HandlingBrowserCommand ();
 browser.intialiseBrowser();
 //browser.verifyBrowserCommands();
 browser.verifyBrowserCommands();
	}

	
		
	}


