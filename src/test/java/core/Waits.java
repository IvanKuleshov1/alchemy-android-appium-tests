package core;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.List;
import java.util.function.BooleanSupplier;

public class Waits {

    public static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static void until(AndroidDriver driver, Duration timeout, BooleanSupplier condition) {
        new FluentWait<>(driver)
                .withTimeout(timeout)
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(Exception.class)
                .until(d -> condition.getAsBoolean());
    }

    public static WebElement visible(AndroidDriver driver, By by, Duration timeout) {
        return new FluentWait<>(driver)
                .withTimeout(timeout)
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .until(d -> {
                    WebElement el = d.findElement(by);
                    return el.isDisplayed() ? el : null;
                });
    }

    public static boolean exists(AndroidDriver driver, By by, Duration timeout) {
        try {
            new FluentWait<>(driver)
                    .withTimeout(timeout)
                    .pollingEvery(Duration.ofMillis(300))
                    .ignoring(NoSuchElementException.class)
                    .until(d -> !d.findElements(by).isEmpty());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public static boolean existsSafe(AndroidDriver driver, By by) {
        try {
            List<WebElement> els = driver.findElements(by);
            return els != null && !els.isEmpty();
        } catch (WebDriverException e) {
            return false;
        }
    }


    public static void untilSoft(Duration timeout, long pollMs, BooleanSupplier condition) {
        long deadline = System.currentTimeMillis() + timeout.toMillis();
        Throwable last = null;

        while (System.currentTimeMillis() < deadline) {
            try {
                if (condition.getAsBoolean()) return;
            } catch (Throwable t) {
                last = t;
            }
            sleep(pollMs);
        }

        if (last != null) {
            throw new TimeoutException("Timeout in untilSoft. Last error: " + last.getMessage(), last);
        }
        throw new TimeoutException("Timeout in untilSoft.");
    }
}