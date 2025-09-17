package dev.nervvvana.opencart.signup;

import dev.nervvvana.opencart.signup.base.FormFieldTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FirstnameFieldTest extends FormFieldTest {

    /**
     * Проверка на ввод спец-символов в поле Имя
     */
    @Test
    public void testNotAlphanumericSymbols() {
        try {
            WebElement firstnameField = driver.findElement(By.name("firstname"));
            firstnameField.click();
            firstnameField.clear();
            firstnameField.sendKeys("вася!;%");

            WebElement btnSubmit = driver.findElement(By.xpath(
                    "//button[@type='submit']"));
            btnSubmit.click();
            Thread.sleep(500);

            WebElement pageHeader = driver.findElement(By.xpath("//h1"));
            Assertions.assertEquals("Регистрация", pageHeader.getText(),
                    "Ошибка! Регистрация прошла с некорректным значением. " +
                            "Поле 'Имя'. Присутствуют спец-символы.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }

}