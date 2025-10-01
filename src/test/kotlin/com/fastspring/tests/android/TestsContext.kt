package com.fastspring.tests.android

import io.appium.java_client.AppiumDriver
import org.apache.commons.io.FileUtils
import org.openqa.selenium.OutputType
import org.openqa.selenium.TakesScreenshot
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import java.io.File

object TestsContext {

    val log: Logger = LoggerFactory.getLogger( TestsContext::class.java )
    var isOnBrowserstack: Boolean? = null
    fun isRunningOnBrowserstack(): Boolean {
        if( isOnBrowserstack != null ) {
           isOnBrowserstack = "true" == System.getProperty("browserstack")
        }
        return isOnBrowserstack!!
    }


    fun _storeSnapshot(screenshotName: String, driver: AppiumDriver) {
        if (isRunningOnBrowserstack()) {
            return
        }
        try {
            val outDir = File("target", driver.getSessionId().toString())
            if (!outDir.exists()) {
                outDir.mkdirs()
            }
            val scrFile = (driver as TakesScreenshot).getScreenshotAs(OutputType.FILE)
            val destFile = File(outDir, screenshotName + "-screenshot.png")
            FileUtils.copyFile(scrFile, destFile)
            log.info("Screenshot stored at {}", destFile.getAbsolutePath())
        } catch (e: Exception) {
            log.warn("Unable to store screenshot", e)
        }
    }
}