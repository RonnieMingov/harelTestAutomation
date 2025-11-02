package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TravelPage {

    //אלמנט זיהוי של תאריך נוכחי
    private static final By DEPARTURE_INPUT_LOCATOR = By.xpath("//*[@id='root']/div/div[2]/div[2]/div[2]/div[1]/div/div/div/div/div[2]/div[1]/div/div/div[2]/div");
    private static final By RETURN_INPUT_LOCATOR = By.xpath("//*[@id='root']/div/div[2]/div[2]/div[2]/div[1]/div/div/div/div/div[2]/div[2]/div/div/div[2]/div");
    private static final Duration WAIT_TIMEOUT = Duration.ofSeconds(10);
    private WebDriver driver;

    @FindBy(how = How.XPATH, using = "(//*[@class='MuiButton-label'])[1]")
    WebElement firstPurchaseButton;

    @FindBy(how = How.XPATH,using = "//*[@id='root']/div/div[2]/div[2]/div[2]/div[1]/div[2]/div/div[4]")
    WebElement europeContinent;

    @FindBy(how = How.XPATH,using = "//*[@id='root']/div/div[2]/div[2]/div[2]/div[3]/div/button/span")
    WebElement nextToDatesButton;

    @FindBy(how = How.ID,using = "nextButton")
    WebElement nextToTravelersButton;

    @FindBy(how = How.XPATH,using = "//*[@id='root']/div/div[2]/div[2]/div[2]/div[2]/span")
    WebElement totalDaysLabel;




    public TravelPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void clickFirstPurchase() {
        firstPurchaseButton.click();
    }

    public void chooseContinent() {
        europeContinent.click();
    }
    public void clickNextToDates() {
        nextToDatesButton.click();
    }

    public void selectDates() {
        //  חישוב ועיצוב התאריכים
        LocalDate departureDate = LocalDate.now().plusDays(7); // תאריך יציאה (+7 ימים)
        LocalDate returnDate = departureDate.plusDays(30);     // תאריך חזרה (+30 ימים)


        DateTimeFormatter internalFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String departureDateString = departureDate.format(internalFormatter);
        String returnDateString = returnDate.format(internalFormatter);

        //  פתיחת לוח השנה ולחיצה על תאריך היציאה
        // לחיצה על שדה הקלט כדי לוודא שלוח השנה נפתח
        driver.findElement(DEPARTURE_INPUT_LOCATOR).click();


        clickDateOnPicker(departureDateString);

        // 3. לחיצה על תאריך החזרה

        driver.findElement(RETURN_INPUT_LOCATOR).click();


        clickDateOnPicker(returnDateString);
    }

    private void clickDateOnPicker(String dateString) {
        WebDriverWait wait = new WebDriverWait(driver, WAIT_TIMEOUT);


        By dateLocator = By.xpath("//button[@data-hrl-bo='" + dateString + "']");

        WebElement dateElement = wait.until(
                ExpectedConditions.elementToBeClickable(dateLocator)
        );

        dateElement.click();
        System.out.println("נבחר תאריך: " + dateString);
    }

    public boolean verifyTotalDays() {
        // השורה הזו מנקה את הטקסט מכל תו שאינו מספר, ואז משווה אותו ל-"30"
        return totalDaysLabel.getText().replaceAll("[^\\d]", "").equals("30");
    }

    public void clickNextToTravelers() {
        nextToTravelersButton.click();
    }

    public boolean verifyTravelersPageOpened() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        final String expectedUrlSegment = "travelers";

        try {
            wait.until(ExpectedConditions.urlContains(expectedUrlSegment));

            System.out.println(" דף פרטי הנוסעים נפתח בהצלחה! ה");

            return true;

        } catch (Exception e) {

            System.out.println(" Verification Failed: דף פרטי הנוסעים לא נטען. ה-URL הנוכחי: " + driver.getCurrentUrl());
            return false;

        }
    }
}
