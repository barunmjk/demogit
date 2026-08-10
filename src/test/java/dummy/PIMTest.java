package tests;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.PIMPage;

public class PIMTest extends BaseTest {
	@Test
	 public void atest() throws Exception { 
		  PIMPage pim= new PIMPage (sdriver);
		  test = report.createTest("Admin Test");
		  pim.getPimlink().click();
		  pim.getEname().get(0).sendKeys("aajao");
		  pim.getEmpId().get(1).sendKeys("EMP121");
		  Actions ac=new Actions(sdriver);
		  pim.getEMPStatus().get(0).click();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ENTER).build().perform(); 
		  Thread.sleep(4000);
		  pim.getInclude().click();
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  ac.sendKeys(Keys.ENTER).build().perform();
		  pim.getEname().get(1).sendKeys("aajao");
		  pim.getjobTitle().click();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ENTER).build().perform();
		  pim.getEMPStatus().get(1).click();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		  Thread.sleep(4000);
		  ac.sendKeys(Keys.ENTER).build().perform();
		 test.pass("Admin Test Passed");
	 }
}
