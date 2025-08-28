package Test1;

import Base.TestBase;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TrianglePage;

public class TriangleTest extends TestBase {
String FirstBox="5";
    String secondbox="5";
    String ThirdBox="5";

    TrianglePage TrianglePageObject;
@Test
    public void FisrtTest() throws InterruptedException {

    TrianglePageObject=new TrianglePage(driver);
    TrianglePageObject.fillData(FirstBox,secondbox,ThirdBox);
    TrianglePageObject.ClickOnIdentifyTriangleTypeBTN();

    String resultText = driver.findElement(By.id("triangle-type")).getText();

    Assert.assertTrue(resultText.contains("Equilateral"));



}


}
