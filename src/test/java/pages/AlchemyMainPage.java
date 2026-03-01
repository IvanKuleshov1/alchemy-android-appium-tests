package pages;

import core.Gestures;
import core.Waits;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class AlchemyMainPage {

    private final AndroidDriver driver;

    private final By playByTextEn = By.xpath("//*[@text='Play' or @content-desc='Play']");

    private static final int PLAY_X1 = 305, PLAY_Y1 = 1402, PLAY_X2 = 776, PLAY_Y2 = 1549;

    public AlchemyMainPage(AndroidDriver driver) {
        this.driver = driver;
    }


    public void ensureInGame() {
        Waits.sleep(1200);

        if (Waits.exists(driver, playByTextEn, Duration.ofSeconds(3))) {
            driver.findElement(playByTextEn).click();
            Waits.sleep(1500);
            return;
        }

        if (isClickableInPlayZone()) {
            tapPlayByBounds();
            Waits.sleep(1500);
        }
    }

    private boolean isClickableInPlayZone() {
        List<WebElement> clickables = driver.findElements(By.xpath("//*[@clickable='true']"));
        for (WebElement el : clickables) {
            String b = el.getAttribute("bounds");
            if (b == null || b.isBlank()) continue;

            if (b.contains("[" + PLAY_X1 + "," + PLAY_Y1 + "]") || b.contains("[" + PLAY_X2 + "," + PLAY_Y2 + "]")) {
                return true;
            }
        }
        return false;
    }

    private void tapPlayByBounds() {
        int cx = PLAY_X1 + (PLAY_X2 - PLAY_X1) / 2;
        int cy = PLAY_Y1 + (PLAY_Y2 - PLAY_Y1) / 2;
        Gestures.tap(driver, cx, cy);
    }
}