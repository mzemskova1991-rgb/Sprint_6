package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Поле «Имя»
    private final By nameInput = By.xpath(".//input[@placeholder='* Имя']");

    // Поле «Фамилия»
    private final By surnameInput = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле «Адрес»
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле «Станция метро»
    private final By metroInput = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле «Телефон»
    private final By phoneInput = By.xpath(".//input[contains(@placeholder,'Телефон')]");

    // Кнопка «Далее»
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Заголовок второй формы «Про аренду» — подтверждение переключения
    private final By rentalFormHeader = By.xpath("//*[contains(text(),'Про аренду')]");

    // Поле «Когда привезти самокат»
    private final By dateInput = By.xpath("//*[contains(@placeholder,'Когда привезти')]");

    // Поле «Срок аренды»
    private final By rentalPeriodDropdown = By.className("Dropdown-arrow");

    // Чекбокс «чёрный жемчуг»
    private final By blackCheckbox = By.id("black");

    // Чекбокс «серая безысходность»
    private final By greyCheckbox = By.id("grey");

    // Поле «Комментарий для курьера»
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка «Заказать»
    private final By orderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");

    // Кнопка подтверждения «Да»
    private final By confirmButton = By.xpath(".//button[text()='Да']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void fillFirstForm(String name, String surname, String address, String metro, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(surnameInput).sendKeys(surname);
        driver.findElement(addressInput).sendKeys(address);
        selectMetroStation(metro);
        setPhone(phone);
    }

    // Выбор станции метро из выпадающего списка
    public void selectMetroStation(String station) {
        WebElement metroField = driver.findElement(metroInput);
        metroField.click();
        metroField.clear();
        metroField.sendKeys(station);
        try {
            Thread.sleep(300); // небольшая пауза для появления списка
        } catch (InterruptedException ignored) {
        }
        metroField.sendKeys(Keys.ARROW_DOWN);
        metroField.sendKeys(Keys.ENTER);
    }

    public void setPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void clickNext() {
        driver.findElement(nextButton).click();
        // Подтверждаем, что переключились на вторую форму «Про аренду»
        wait.until(ExpectedConditions.visibilityOfElementLocated(rentalFormHeader));
    }

    public void fillSecondForm(String date, String rentalPeriod) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dateInput));
        driver.findElement(dateInput).sendKeys(date);
        driver.findElement(rentalPeriodDropdown).click();
        By periodOption = By.xpath(".//div[@class='Dropdown-option' and text()='" + rentalPeriod + "']");
        wait.until(ExpectedConditions.elementToBeClickable(periodOption));
        driver.findElement(periodOption).click();
    }

    // Выбор цвета самоката: "black" или "grey"
    public void selectColor(String color) {
        if ("black".equalsIgnoreCase(color)) {
            driver.findElement(blackCheckbox).click();
        } else if ("grey".equalsIgnoreCase(color)) {
            driver.findElement(greyCheckbox).click();
        } else {
            throw new IllegalArgumentException("Неизвестный цвет: " + color);
        }
    }

    // Комментарий для курьера (опционально)
    public void setComment(String comment) {
        if (comment != null && !comment.isEmpty()) {
            driver.findElement(commentInput).sendKeys(comment);
        }
    }

    public void clickOrder() {
        WebElement button = driver.findElement(orderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
        driver.findElement(confirmButton).click();
    }
}