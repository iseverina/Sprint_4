package ru.yandex.praktikum.tests;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.praktikum.pages.MainPage;
import ru.yandex.praktikum.pages.OrderPage;


@RunWith(Parameterized.class)

public class OrderTest extends BaseTest {

    private final EntryPoint entryPoint;

    private final String name;
    private final String surname;
    private final String address;
    private final String metro;
    private final String phone;

    private final String date;
    private final String rent;
    private final boolean black;
    private final boolean grey;
    private final String comment;

    public enum EntryPoint { TOP, BOTTOM }

    public OrderTest(EntryPoint entryPoint, String name, String surname, String address, String metro, String phone, String date,
                     String rent, boolean black, boolean grey, String comment) {
        this.entryPoint = entryPoint;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.rent = rent;
        this.black = black;
        this.grey = grey;
        this.comment = comment;
    }

    @Parameterized.Parameters

    public static Object[][] data ()

    {
        return new Object[][]

                {
                        {EntryPoint.TOP, "Юлия", "Иванова", "Москва, Тверская 1", "Тверская", "+79990000001", "20.12.2025", "сутки", true, false, "Позвонить за 10 минут"},
                        {EntryPoint.BOTTOM, "Юлия", "Иванова", "Москва, Тверская 1", "Тверская", "+79990000001", "20.12.2025", "сутки", true, false, "Позвонить за 10 минут"},
                        {EntryPoint.TOP, "Виктор", "Петров", "Арбат 10", "Арбатская", "+79990000002", "25.12.2025", "двое суток", false, true, "Оставить у охраны"},
                        {EntryPoint.BOTTOM, "Виктор", "Петров", "Арбат 10", "Арбатская", "+79990000002", "25.12.2025", "двое суток", false, true, "Оставить у охраны"}
                };
    }

@Test
    public void orderScooterPositiveFlow () {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookieButton();


    if (entryPoint == EntryPoint.TOP) {
        mainPage.clickTopOrder();
    } else {
        mainPage.clickBottomOrder();
    }

    OrderPage orderPage = new OrderPage(driver);
    orderPage.fillFirstPage(name, surname, address, metro, phone);
    orderPage.fillSecondPage(date, rent, black, grey, comment);
    orderPage.submitOrder();
    orderPage.checkSuccessPopUp();
    }
}


