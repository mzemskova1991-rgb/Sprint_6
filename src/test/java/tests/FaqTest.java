package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.HomePage;

public class FaqTest extends BaseTest {

    private static final String[] EXPECTED_ANSWERS = {
            "Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.",
            "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.",
            "Только начиная с завтрашнего дня. Но скоро станем расторопнее.",
            "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.",
            "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.",
            "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.",
            "Да, обязательно. Всем самокатов! И Москве, и Московской области."
    };

    @ParameterizedTest
    @CsvSource({
            "chrome, 0", "firefox, 0",
            "chrome, 1", "firefox, 1",
            "chrome, 2", "firefox, 2",
            "chrome, 3", "firefox, 3",
            "chrome, 4", "firefox, 4",
            "chrome, 5", "firefox, 5",
            "chrome, 6", "firefox, 6",
            "chrome, 7", "firefox, 7"
    })
    public void checkFaqAnswers(String browser, int questionIndex) {
        initDriver(browser);  // ← обязательно первой строкой

        HomePage homePage = new HomePage(driver);
        homePage.waitForPageLoad();
        homePage.clickQuestion(questionIndex);
        String actualAnswer = homePage.getAnswerText(questionIndex);

        Assertions.assertEquals(EXPECTED_ANSWERS[questionIndex], actualAnswer,
                "Неверный текст для вопроса " + questionIndex);
    }
}