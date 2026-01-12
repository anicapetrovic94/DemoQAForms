package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class PracticeFormPage {

    WebDriver driver;

    WebElement firstNameField;
    WebElement lastNameField;
    WebElement emailField;
    WebElement genderField;
    List<WebElement> genderFieldsList;
    WebElement mobileField;
    WebElement dateOfBirthField;
    WebElement monthField;
    WebElement yearField;
    List<WebElement> dayFields;
    WebElement subjectsField;
    WebElement hobbiesField;
    WebElement pictureField;
    WebElement currentAddressField;
    WebElement stateField;
    WebElement cityField;
    WebElement submitButton;

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getFirstNameField() {
        return driver.findElement(By.id("firstName"));
    }

    public WebElement getCityField() {
        return driver.findElement(By.id("city"));
    }

    public WebElement getLastNameField() {
        return driver.findElement(By.id("lastName"));
    }

    public WebElement getEmailField() {
        return driver.findElement(By.id("userEmail"));
    }

    public WebElement getGenderField() {
        return driver.findElement(By.cssSelector("label[title^='gender-radio']"));
    }

    public WebElement getMobileField() {
        return driver.findElement(By.id("userNumber"));
    }

    public WebElement getDateOfBirthField() {
        return driver.findElement(By.id("dateOfBirthInput"));
    }

    public WebElement getMonthField() {
        return driver.findElement(By.className("react-datepicker__month-select"));
    }

    public WebElement getYearField() {
        return driver.findElement(By.className("react-datepicker__year-select"));
    }

    public List<WebElement> getDayFields() {
        return driver.findElements(By.className("react-datepicker__day"));
    }

    public WebElement getSubjectsField() {
        return driver.findElement(By.id("subjectsContainer"));
    }

    public WebElement getHobbiesField() {
        return driver.findElement(By.cssSelector("label[title^='hobbies-checkbox']"));
    }

    public WebElement getPictureField() {
        return driver.findElement(By.id("uploadPicture"));
    }

    public WebElement getCurrentAddressField() {
        return driver.findElement(By.id("currentAddress"));
    }

    public WebElement getStateField() {
        return driver.findElement(By.id("state"));
    }

    public WebElement getSubmitButton() {
        return driver.findElement(By.id("submit"));
    }

    public List<WebElement> getGenderFieldsList() {
        return driver.findElements(By.cssSelector("label[title^='for=gender-radio']"));
    }

    // -----------------------------

    public void inputFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void inputLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void inputEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void clickOnGenderButton(String gender) {
        for (int i = 0; i< getGenderFieldsList().size(); i++) {
            if(getGenderFieldsList().get(i).getText().equals(gender)) {
                getGenderFieldsList().get(i).click();
            }
        }
    }

    public void inputMobile(String number) {
        getMobileField().clear();
        getMobileField().sendKeys(number);
    }

    public void clickOnCalendar() {
        getDateOfBirthField().click();
    }

    public void chooseMonth(String month) {
        Select select = new Select(getMonthField());
        select.selectByContainsVisibleText(month);
    }

    public void chooseYear(String year) {
        Select selectYear = new Select(getYearField());
        selectYear.selectByContainsVisibleText(year);
    }

    public void chooseDay(String day) {
        for (int i=0; i< getDayFields().size(); i++) {
            if (getDayFields().get(i).getText().equals(day)) {
                getDayFields().get(i).click();
                break;
            }
        }
    }

    public void inputSubjectField(String subject) {
        getSubjectsField().clear();
        getSubjectsField().sendKeys(subject);
    }

    public void inputCurrentAddressField(String address) {
        getCurrentAddressField().clear();
        getCurrentAddressField().sendKeys(address);
    }

    public void selectState(String state) {
        getStateField().click();
        //getStateField().sendKeys(state);
        //getStateField().click();
    }



}
