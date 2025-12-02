package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAxes {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		
		//self selects the current node 
		
		String Self=driver.findElement(By.xpath("//a[contains(text(),'GSFC')]/self::a")).getText();
		System.out.println("Self : "+Self);
		
		
		//parent selects the parent of the current node
		
		String parent=driver.findElement(By.xpath("//a[contains(text(),'GSFC')]/parent::td")).getText();
		System.out.println("Parent : "+parent);
		
		
		//Child selects all childrens of the current node
		
		List<WebElement>childs=driver.findElements(By.xpath("//a[contains(text(),'GSFC')]/ancestor::tr/child::td"));
		System.out.println("Number of Childs elements  : "+childs.size());
		
		//Ancestor selects the ancestors (parent ,grand parent, etc)
		
		String ancestor=driver.findElement(By.xpath("//a[contains(text(),'GSFC')]/ancestor::tr")).getText();
		System.out.println("Anchestor : "+ancestor);
		
		
		//descendants selects all childrens of the current node
		
		List<WebElement>descendants=driver.findElements(By.xpath("//a[contains(text(),'GSFC')]/ancestor::tr/descendant::*"));
		System.out.println("Number of Childs elements  : "+descendants.size());
		
		//following  nodes selects all after the current node
		
		List<WebElement>following=driver.findElements(By.xpath("//a[contains(text(),'GSFC')]/ancestor::tr/following::tr"));
		System.out.println("Number of following elements  : "+following.size());
		
		//preceding nodes selects all after the current node
		
		List<WebElement>preceding=driver.findElements(By.xpath("//a[contains(text(),'GSFC')]/ancestor::tr/preceding::tr"));
		System.out.println("Number of preceding elements  : "+preceding.size());
		
		
		//following-sibling nodes selects all after the current node
		
		List<WebElement>sibling1=driver.findElements(By.xpath("//a[contains(text(),'GSFC')]/ancestor::tr/following-sibling::tr"));
		System.out.println("Number of following-sibling elements  : "+sibling1.size());
				
				
		//preceding nodes selects all before  the current node
				
		List<WebElement>sibling2=driver.findElements(By.xpath("//a[contains(text(),'GSFC')]/ancestor::tr/preceding-sibling::tr"));
		System.out.println("Number of preceding-sibling elements  : "+sibling2.size());
				

		driver.quit();

	}

}
