package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.HomePage;
import pages.OrderPage;
import pages.OrderSuccessPage;

public class OrderTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({
            // browser, name, surname, address, metro, phone, date, rentalPeriod, color, comment, entryPoint
            "chrome,  Иван, Иванов, ул. Ленина 1, Черкизовская, 89991112233, 25.12.2025, сутки, black, Позвонить за час, header",
            "firefox, Иван, Иванов, ул. Ленина 1, Черкизовская, 89991112233, 25.12.2025, сутки, black, Позвонить за час, header",
            "chrome,  Петр, Петров, ул. Пушкина 2, Сокольники,   89994445566, 26.12.2025, двое суток, grey, Домофон не работает, footer",
            "firefox, Петр, Петров, ул. Пушкина 2, Сокольники,   89994445566, 26.12.2025, двое суток, grey, Домофон не работает, footer"
    })
    public void checkPositiveOrderFlow(String browser, String name, String surname, String address,
                                       String metro, String phone, String date,
                                       String rentalPeriod, String color, String comment,
                                       String entryPoint) {
        initDriver(browser);

        HomePage homePage = new HomePage(driver);
        homePage.waitForPageLoad();

        if ("header".equals(entryPoint)) {
            homePage.clickOrderButtonHeader();
        } else {
            homePage.clickOrderButtonFooter();
        }

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillFirstForm(name, surname, address, metro, phone);
        orderPage.clickNext();
        orderPage.fillSecondForm(date, rentalPeriod);
        orderPage.selectColor(color);
        orderPage.setComment(comment);
        orderPage.clickOrder();
        orderPage.confirmOrder();

        OrderSuccessPage successPage = new OrderSuccessPage(driver);
        String successText = successPage.getSuccessText();
        Assertions.assertTrue(successText.contains("Заказ оформлен"),
                "Окно успешного заказа не появилось. Текст: " + successText);
    }
}