package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderSuccessPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Заголовок «Заказ оформлен»
    private final By successHeader = By.xpath(".//div[contains(@class,'Order_ModalHeader__3FDaJ')]");

    public OrderSuccessPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public String getSuccessText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successHeader));
        return driver.findElement(successHeader).getText();
    }
}