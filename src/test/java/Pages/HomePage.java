package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage {

    WebDriver driver;
    List<WebElement> listofElements;


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getListofElements() {
        return driver.findElements(By.className("card-up"));
    }

    // ----------------------

    public void scroll(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void clickOnElement(String element) {
        for (int i = 0; i< getListofElements().size(); i++) {
            if (getListofElements().get(i).getText().contains(element)) {
                getListofElements().get(i).click();
                break;
            }
        }
    }

    public void clickOnForms() {
        getListofElements().get(1).click();
    }





}
