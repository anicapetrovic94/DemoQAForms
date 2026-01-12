package Tests;

import Base.BaseTest;
import Pages.FormsPage;
import Pages.HomePage;
import Pages.PracticeFormPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddingForm extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demoqa.com/");

        homePage = new HomePage(driver);
        formsPage = new FormsPage(driver);
        practiceFormPage = new PracticeFormPage(driver);
    }

    @Test
    public void addNewForm() {
        WebElement elements = driver.findElement(By.className("card-up"));
        homePage.scroll(elements);
        homePage.clickOnForms();
        formsPage.clickOnPracticeFormButton("Practice Form");
        //practiceFormPage.clickOnGenderButton("Male");
        homePage.scroll(practiceFormPage.getDateOfBirthField());
        practiceFormPage.clickOnCalendar();
        practiceFormPage.chooseMonth("March");
        practiceFormPage.chooseYear("1994");
        practiceFormPage.chooseDay("15");
        practiceFormPage.selectState("NCR");


    }
}
