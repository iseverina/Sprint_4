package ru.yandex.praktikum.pages;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;


    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //===Главная страница===

    // Кнопка куки
    private final By cookieAcceptButton = By.id("rcc-confirm-button");

    //===Order===

    // Кнопка "Заказать" сверху
    private final By topOrderButton = By.xpath("(//button[normalize-space()='Заказать'])[1]");
    // Кнопка "Заказать" снизу
    private final By bottomOrderButton = By.xpath("(//button[normalize-space()='Заказать'])[last()]");

    // Клик по кнопке куки
    public void clickCookieButton () {
        if (!driver.findElements(cookieAcceptButton).isEmpty()) {
            driver.findElement(cookieAcceptButton).click();
        }
    }

    // Клик по верхней кнопке "Заказать"
    public void clickTopOrder () {
        driver.findElement(topOrderButton).click();
    }

    // Клик по кнопке куки

    // Клик по нижней кнопке "Заказать"
    public void clickBottomOrder() {
        driver.findElement(bottomOrderButton).click();
    }

    //===FAQ===

    // Скролл страницы
    public void scrollToFaq() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView();",
                driver.findElement(faqQuestion(0))
        );
    }

    // Локатор вопроса FAQ по индексу (0-7)
    private By faqQuestion(int index) {
        return By.id("accordion__heading-" + index);
    }

    // Локатор ответа FAQ по индексу (0-7)
    private By faqAnswer(int index) {
        return By.id("accordion__panel-" + index);
    }
    // Клик по вопросу и ожидание ответа
    public void clickFaqQuestion (int index) {
        driver.findElement(faqQuestion(index)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(faqAnswer(index)));
    }
    // Получение ответа
    public String getFaqAnswerText(int index) {
        return driver.findElement(faqAnswer(index)).getText();

    }
}
