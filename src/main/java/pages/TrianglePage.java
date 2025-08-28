package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TrianglePage {
    WebDriver driver;


        public TrianglePage(WebDriver driver)

        {
            this.driver = driver;
        }



private By Side1= By.id("side1");
    private By Side2= By.id("side2");
    private By Side3= By.id("side3");

    private By IdentifyTriangleTypeBTN= By.id("identify-triangle-action");



    public  void fillData(String slide1Number , String slide2Number, String slide3Number)
    {

        driver.findElement(Side1).sendKeys(slide1Number);
        driver.findElement(Side2).sendKeys(slide2Number);
        driver.findElement(Side3).sendKeys(slide3Number);


    }

public void ClickOnIdentifyTriangleTypeBTN()
{

    driver.findElement(IdentifyTriangleTypeBTN).click();
}



}
