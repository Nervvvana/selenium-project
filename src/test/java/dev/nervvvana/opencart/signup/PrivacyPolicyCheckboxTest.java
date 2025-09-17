package dev.nervvvana.opencart.signup;

import dev.nervvvana.opencart.signup.base.FormFieldTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class PrivacyPolicyCheckboxTest extends FormFieldTest {

    /**
     * Проверка на регистрацию без согласия с политикой
     */
    @Test
    public void testCheckboxDisabled() {
        try {
            WebElement policyCheckbox = driver.findElement(By.xpath(
                    "//input[@name='agree' and @type='checkbox']"));
            policyCheckbox.click();

            WebElement btnSubmit = driver.findElement(By.xpath(
                    "//button[@type='submit']"));
            btnSubmit.click();
            Thread.sleep(500);

            WebElement pageHeader = driver.findElement(By.xpath("//h1"));
            Assertions.assertEquals("Регистрация", pageHeader.getText(),
                    "Ошибка! Регистрация прошла с некорректным значением. " +
                            "Чек-бокс 'Privacy Policy'. Отсутствует отметка о согласии с политикой.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }

}
