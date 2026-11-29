package com.fronz.infeel

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.rule.ActivityTestRule
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiSelector
import androidx.test.uiautomator.Until
import org.junit.Rule
import org.junit.Test
import tools.fastlane.screengrab.Screengrab

/**
 * Captures screenshots for F-Droid / Play Store metadata.
 *
 * Run via fastlane:  fastlane screenshots
 * Or manually:      ./gradlew assembleDebug assembleDebugAndroidTest
 *                   screengrab (or adb shell am instrument)
 */
class ScreenshotTest {

    @get:Rule
    val activityRule = ActivityTestRule(MainActivity::class.java)

    private val device: UiDevice by lazy {
        UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
    }

    @Test
    fun captureScreenshots() {
        // Wait for app to launch
        device.wait(Until.hasObject(By.pkg("com.fronz.infeel")), 5000)

        // 1. Wheel screen (level 1)
        Thread.sleep(1000)
        Screengrab.screenshot("01_wheel_level1")

        // 2. Tap a core emotion to get to level 2
        val happyEmotion = device.findObject(UiSelector().textContains("Happy"))
        if (happyEmotion != null) {
            happyEmotion.click()
            Thread.sleep(1000)
            Screengrab.screenshot("02_wheel_level2")

            // 3. Tap a sub emotion to get to level 3
            val subEmotion = device.findObject(UiSelector().textContains("Optimistic"))
            if (subEmotion != null) {
                subEmotion.click()
                Thread.sleep(1000)
                Screengrab.screenshot("03_wheel_level3")
            }
        }

        // 4. Navigate to History tab
        val historyTab = device.findObject(UiSelector().textContains("History"))
            ?: device.findObject(UiSelector().descriptionContains("History"))
        if (historyTab != null) {
            historyTab.click()
            Thread.sleep(1000)
            Screengrab.screenshot("04_history")
        }

        // 5. Navigate to Stats tab
        val statsTab = device.findObject(UiSelector().textContains("Stats"))
            ?: device.findObject(UiSelector().descriptionContains("Stats"))
        if (statsTab != null) {
            statsTab.click()
            Thread.sleep(1000)
            Screengrab.screenshot("05_stats")
        }

        // 6. Navigate to Settings tab
        val settingsTab = device.findObject(UiSelector().textContains("Settings"))
            ?: device.findObject(UiSelector().descriptionContains("Settings"))
        if (settingsTab != null) {
            settingsTab.click()
            Thread.sleep(1000)
            Screengrab.screenshot("06_settings")
        }
    }
}
