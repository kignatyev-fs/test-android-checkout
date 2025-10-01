package com.fastspring.tests.android

import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.options.UiAutomator2Options
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.testng.annotations.AfterMethod
import org.testng.annotations.BeforeMethod
import java.net.URI

open class AppiumTest {
    var log: Logger = LoggerFactory.getLogger(AppiumTest::class.java)

    lateinit var driver: AndroidDriver

    @BeforeMethod(alwaysRun = true)
    @Throws(Exception::class)
    fun setUp() {

        val options: UiAutomator2Options = UiAutomator2Options()

        if ("true".equals(System.getProperty("browserstack"))) {
            driver = AndroidDriver(URI("http://127.0.0.1:4723/wd/hub").toURL(), options)
        } else {
            options.setPlatformName("Android")
            options.setDeviceName("emulator-5554")
            //        options.setDeviceName("adb-3B301JEKB01477-2yy7L0._adb-tls-connect._tcp");
            options.setApp("/Users/kignatyev/codebase/sellers-simulation/android-with-webview-checkout/app/build/outputs/apk/debug/app-debug.apk")
            options.setAppPackage("com.fastspring.example.androidwithwebview") // Replace with your app's package
            options.setAppActivity("com.fastspring.example.androidwithwebview.MainActivity") // Replace with your app's main activity
            driver = AndroidDriver(URI("http://127.0.0.1:4723/").toURL(), options)
        }

        val sessionId: String = driver.getSessionId().toString()
        log.info("APPIUM Session ID: {}", sessionId)
    }

    @AfterMethod(alwaysRun = true)
    @Throws(Exception::class)
    fun tearDown() {
        driver.quit()
    }


}
