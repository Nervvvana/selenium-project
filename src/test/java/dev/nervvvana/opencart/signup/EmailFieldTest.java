package dev.nervvvana.opencart.signup;

import dev.nervvvana.opencart.signup.base.FormFieldTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class EmailFieldTest extends FormFieldTest {

    /**
     * Проверка на ввод email без имени пользователя в поле E-mail
     */
    @Test
    public void testEmailWithoutNickname() {
        try {
            WebElement emailField = driver.findElement(By.name("email"));
            emailField.click();
            emailField.clear();
            emailField.sendKeys("@mail.ru");

            WebElement btnSubmit = driver.findElement(By.xpath(
                    "//button[@type='submit']"));
            btnSubmit.click();
            Thread.sleep(500);

            WebElement pageHeader = driver.findElement(By.xpath("//h1"));
            Assertions.assertEquals("Регистрация", pageHeader.getText(),
                    "Ошибка! Регистрация прошла с некорректным значением. " +
                            "Поле 'E-mail'. В email отсутствует имя пользователя.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }

}
