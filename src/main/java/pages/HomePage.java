package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Кнопка «Заказать» вверху страницы
    private final By orderButtonHeader = By.xpath(".//button[@class='Button_Button__ra12g' and text()='Заказать']");

    // Кнопка «Заказать» внизу страницы
    private final By orderButtonFooter = By.xpath(".//button[contains(@class,'Button_Middle__1CSJM') and text()='Заказать']");

    // Кнопка принятия cookie
    private final By cookieAcceptButton = By.id("rcc-confirm-button");

    // Баннер cookie
    private final By cookieBanner = By.className("App_CookieText__1sbqp");

    // Префикс id для вопросов FAQ
    private final String questionLocator = "accordion__heading-";

    // Префикс id для ответов FAQ
    private final String answerLocator = "accordion__panel-";

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderButtonHeader));
        closeCookieBanner();
    }

    private void closeCookieBanner() {
        try {
            WebElement acceptButton = wait.until(ExpectedConditions.elementToBeClickable(cookieAcceptButton));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", acceptButton);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", acceptButton);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieBanner));
        } catch (Exception ignored) {
            // Баннер отсутствует
        }
    }

    public void clickOrderButtonHeader() {
        closeCookieBanner();
        WebElement button = driver.findElement(orderButtonHeader);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public void clickOrderButtonFooter() {
        closeCookieBanner();
        WebElement button = driver.findElement(orderButtonFooter);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public void clickQuestion(int index) {
        closeCookieBanner();
        By question = By.id(questionLocator + index);
        WebElement questionElement = driver.findElement(question);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", questionElement);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", questionElement);
    }

    public String getAnswerText(int index) {
        By answer = By.id(answerLocator + index);
        wait.until(ExpectedConditions.visibilityOfElementLocated(answer));
        return driver.findElement(answer).getText();
    }
}