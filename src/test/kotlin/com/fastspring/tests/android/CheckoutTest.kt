package com.fastspring.tests.android


import io.appium.java_client.AppiumBy
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import org.testng.Assert
import org.testng.annotations.Test
import java.time.Duration

class CheckoutTest : AppiumTest() {
    @Test
    @Throws(Exception::class)
    fun testEmbeddedCheckout() {
        val buyButtonElement = WebDriverWait(driver, Duration.ofSeconds(30)).until<WebElement?>(
            ExpectedConditions.elementToBeClickable(AppiumBy.id("com.fastspring.example.androidwithwebview:id/button_buy"))
        )
        Assert.assertNotNull(buyButtonElement)
        buyButtonElement!!.click()
        Thread.sleep(3000)
        val contextNames = driver.getContextHandles()
        for (contextName in contextNames) {
            if (contextName.contains("WEBVIEW")) {
                driver.context(contextName)
                break
            }
        }

        val addProductButton = WebDriverWait(driver, Duration.ofSeconds(10)).until<WebElement?>(
            ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id=\"add-product\"]"))
        )

        Assert.assertNotNull(addProductButton)
        addProductButton!!.click()
        Thread.sleep(1000)

        val checkoutButton = driver.findElement(By.xpath("//button[@id=\"checkout\"]"))
        checkoutButton.click()
        Thread.sleep(6000)
        //        String emailFieldXpath = "//android.widget.EditText[@resource-id='contact-email']";
//        WebElement emailField = new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.presenceOfElementLocated(By.xpath(emailFieldXpath)));
//        Assert.assertNotNull(emailField);
//        emailField.sendKeys("kignatyev+androidtest@fastspring.com");
//        storeSnapshot("checkout-loaded",driver)

        executeCreditCardPurchase()
//        Thread.sleep(5000)
//        storeSnapshot("purchase-completed",driver)
    }

    private fun executeCreditCardPurchase() {
        val emailXpath = "//android.widget.EditText[@resource-id='contact-email']"
        val fNameXpath = "//android.widget.EditText[@resource-id='contact-first-name']"
        val lNameXpath = "//android.widget.EditText[@resource-id='contact-last-name']"
        val ccNumXpath = "//android.widget.EditText[@resource-id='card-number']"
        val ccExpireMMYYXpath = "//android.widget.EditText[@resource-id='card-expire-month-year']"
        val ccSecurityXpath = "//android.widget.EditText[@resource-id='card-security']"
        val postalCodeXpath = "//android.widget.EditText[@resource-id='postal']"
        val buyButtonXpath = "//android.widget.Button[@text='Pay $110.30']" // bad button, must have ID

        val popupIframe = driver.findElement(By.id("fsc-popup-frame"))
        driver.switchTo().frame(popupIframe)
        val em = driver.findElement( By.id("contact-email"))

        fillInputAtId("contact-email", "kignatyev+android@fastspring.com")
        fillInputAtId("contact-first-name", "Konstantin")
        fillInputAtId("contact-last-name", "Ignatyev")
        fillInputAtId("card-number", "4242424242424242")
        fillInputAtId("card-security", "*HRJX")
        fillInputAtId("card-expire-month-yea", "1229")
        fillInputAtId("postal", "98034")
        Thread.sleep(5000)//need time to calculate taxes
        clickOn(buyButtonXpath)
        Thread.sleep(5000)
    }

    private fun fillInputAtId(id: String, data: String) {
        driver.findElement( By.id(id)).sendKeys(data)
    }


    private fun clickOn(xpath: String) {
        driver.findElement(By.xpath(xpath)).click()
    }

    private fun fillInputAt(xpath: String, data: String) {
        driver.findElement(By.xpath(xpath)).sendKeys(data)
    }
}
