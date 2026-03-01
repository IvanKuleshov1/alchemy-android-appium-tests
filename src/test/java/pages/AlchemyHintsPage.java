package pages;

import core.Waits;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;

import java.time.Duration;

public class AlchemyHintsPage {

    private final AndroidDriver driver;

    private final AlchemyMainPage mainPage;
    private final TopHintsWidget top;
    private final HintsPage hintsPage;

    private final By adClose = By.xpath(
            "//*[@class='android.widget.Button' and (@text='Close' or @content-desc='Close' or @text='CLOSE' or @content-desc='CLOSE')]"
    );

    private final By rewardGranted = By.xpath(
            "//*[contains(@text,'Reward granted') or contains(@content-desc,'Reward granted')]"
    );

    public AlchemyHintsPage(AndroidDriver driver) {
        this.driver = driver;
        this.mainPage = new AlchemyMainPage(driver);
        this.top = new TopHintsWidget(driver);
        this.hintsPage = new HintsPage(driver);
    }

    public void openFromTopPlus() {
        mainPage.ensureInGame();
        top.tapPlus();
        hintsPage.waitOpened();
    }


    public void watchAdUntilHintsBecome4() {
        hintsPage.tapWatchWhenReady();

        Waits.untilSoft(Duration.ofSeconds(150), 2000, () ->
                Waits.existsSafe(driver, rewardGranted) || Waits.existsSafe(driver, adClose)
        );

        safeBack();
        Waits.sleep(1200);

        if (Waits.existsSafe(driver, adClose)) {
            try {
                driver.findElement(adClose).click();
            } catch (Exception ignored) {
                // ignore
            }
            Waits.sleep(1200);
            safeBack();
            Waits.sleep(1200);
        }

        Waits.untilSoft(Duration.ofSeconds(30), 1500, () ->
                hintsPage.isOpened() || top.readHintsCount() >= 0
        );

        Waits.untilSoft(Duration.ofSeconds(60), 1500, () -> top.readHintsCount() == 4);
    }

    private void safeBack() {
        try {
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
        } catch (Exception ignored) {
            // ignore
        }
    }
}