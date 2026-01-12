package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class FormsPage {

    WebDriver driver;

    List<WebElement> menuList;

    public FormsPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getMenuList() {
        return driver.findElements(By.className("menu-list"));
    }

    // ---------------

    public void clickOnPracticeFormButton(String element) {
        for (int i = 0; i< getMenuList().size(); i++) {
            if(getMenuList().get(i).getText().equals(element)) {
                getMenuList().get(i).click();
                break;
            }
        }
    }
}
