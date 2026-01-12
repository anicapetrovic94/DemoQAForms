package Base;

import Pages.FormsPage;
import Pages.HomePage;
import Pages.PracticeFormPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    public WebDriver driver;
    public HomePage homePage;
    public FormsPage formsPage;
    public PracticeFormPage practiceFormPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
    }
}
