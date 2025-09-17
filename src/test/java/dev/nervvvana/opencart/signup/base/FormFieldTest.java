package dev.nervvvana.opencart.signup.base;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class FormFieldTest {

    protected static WebDriver driver;

    protected static Random random;

    protected static final String PAGE_URL = "http://217.74.37.176/?route=account/register&language=ru-ru";

    @BeforeAll
    protected static void setUp() {
        driver = new FirefoxDriver();
        random = new Random();
        System.setProperty("webdriver.geckodriver.driver", "src/main/resources/geckodriver.exe");
    }

    @BeforeEach
    protected void formSetUp() {
        driver.manage().timeouts().pageLoadTimeout(10, TimeUnit.SECONDS);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        driver.get(PAGE_URL);

        // Заполнение формы валидными значениями
        fillFormWithValidValues();
    }

    protected static void fillFormWithValidValues() {
        // Имя
        WebElement firstnameField = driver.findElement(By.name("firstname"));
        firstnameField.click();
        firstnameField.sendKeys("вася");

        // Фамилия
        WebElement lastnameField = driver.findElement(By.name("lastname"));
        lastnameField.click();
        lastnameField.sendKeys("пупкин");

        // Email
        WebElement emailField = driver.findElement(By.name("email"));
        emailField.click();
        emailField.sendKeys("vasyapupkin" + random.nextLong() + "@mail.ru");

        // Пароль
        WebElement passwordField = driver.findElement(By.name("password"));
        passwordField.click();
        passwordField.sendKeys("Vasya123%");


        // Подписка на новости (отключение)
        WebElement followingNewsCheckbox = driver.findElement(By.xpath(
                "//input[@name='newsletter' and @type='checkbox']"));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);",
                followingNewsCheckbox);
        try {
            // После ввода пароля firefox выводит сообщение
            // об опасности ввода данных на этом сайте
            // (используется http вместо https).
            // Данное сообщение перекрывает чекбокс и не дает по нему кликнуть,
            // пока страница не проскролится.
            // Поэтому добавил задержку перед кликом, чтобы страница успела проскролиться.
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (followingNewsCheckbox.isSelected()) {
            followingNewsCheckbox.click();
        }

        // Согласие с политикой
        WebElement privacyPolicyCheckbox = driver.findElement(By.xpath(
                "//input[@name='agree' and @type='checkbox']"));
        if (!privacyPolicyCheckbox.isSelected()) {
            privacyPolicyCheckbox.click();
        }
    }

}
