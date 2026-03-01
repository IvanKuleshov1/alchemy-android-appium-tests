package pages;

import core.Waits;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import java.time.Duration;

public class HintsPage {
    private final AndroidDriver driver;

    private final By title = By.xpath("//*[@text='Get hints' or @content-desc='Get hints']");
    private final By watch = By.xpath("//*[@text='Watch' or @content-desc='Watch']");
    private final By loading = By.xpath("//*[@text='Loading' or @content-desc='Loading']");

    public HintsPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void waitOpened() {
        Waits.visible(driver, title, Duration.ofSeconds(20));
    }

    public void tapWatchWhenReady() {
        waitOpened();

        Waits.untilSoft(Duration.ofSeconds(90), 1500, () -> {
            boolean watchNow = Waits.existsSafe(driver, watch);
            boolean loadingNow = Waits.existsSafe(driver, loading);
            return watchNow && !loadingNow;
        });

        Waits.visible(driver, watch, Duration.ofSeconds(20)).click();
    }

    public boolean isOpened() {
        return Waits.existsSafe(driver, title);
    }
}