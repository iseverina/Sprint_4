package ru.yandex.praktikum.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private  final WebDriverWait wait;


    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Оформление заказа Шаг 1

    private final By firstName = By.xpath("//input[@placeholder='* Имя']");
    private final By lastName = By.xpath("//input[@placeholder='* Фамилия']");
    private final By address = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By station = By.xpath("//input[@placeholder='* Станция метро']");
    private final By telNumber = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath("//button[normalize-space()='Далее']");

    // Оформление заказа Шаг 2

    private final By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentDropDown = By.xpath("//div[contains(@class,'Dropdown-control')]");
    private final By courierComment = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private final By blackColor = By.id("black");
    private final By greyColor = By.id("grey");

    private final By orderButton = By.xpath("//div[contains(@class,'Order_Buttons')]//button[normalize-space()='Заказать']");
    private final By confirmButton = By.xpath("//button[normalize-space()='Да']");

    private final By successHeader = By.xpath("//div[contains(@class,'Order_ModalHeader') and contains(.,'Заказ оформлен')]");

    public void fillFirstPage (String name, String surname, String addr, String metroStation, String phoneNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(name);
        driver.findElement(lastName).sendKeys(surname);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(station).sendKeys(metroStation);
        driver.findElement(station).sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
        driver.findElement(telNumber).sendKeys(phoneNumber);
        driver.findElement(nextButton).click();
    }

    public void fillSecondPage (String date,String rentOption, boolean isBlack, boolean isGrey, String comment) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dateField)).sendKeys(date);
        driver.findElement(dateField).sendKeys(Keys.ENTER);

        driver.findElement(rentDropDown).click();
        By rentOptionText = By.xpath("//div[contains(@class,'Dropdown-option') and normalize-space()='" + rentOption+ "']");
        wait.until(ExpectedConditions.elementToBeClickable(rentOptionText)).click();

        if (isBlack) driver.findElement(blackColor).click();
        if (isGrey) driver.findElement(greyColor).click();

        driver.findElement(courierComment).sendKeys(comment);
    }

    public void submitOrder() {
        driver.findElement(orderButton).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }


    public void checkSuccessPopUp () {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successHeader));
    }
}


