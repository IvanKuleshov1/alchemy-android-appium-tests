package tests;

import core.DeviceState;
import core.DriverFactory;
import core.Waits;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.AlchemyHintsPage;
import pages.AlchemyMainPage;
import pages.TopHintsWidget;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class AlchemyHintsRewardTest {

    private AndroidDriver driver;

    @BeforeEach
    void reset() {
        DeviceState.clearApp("com.ilyin.alchemy");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    void shouldIncreaseHintsTo4() {
        driver = DriverFactory.create();
        driver.activateApp("com.ilyin.alchemy");

        Waits.sleep(1500);

        AlchemyMainPage main = new AlchemyMainPage(driver);
        main.ensureInGame();

        TopHintsWidget top = new TopHintsWidget(driver);

        Waits.untilSoft(Duration.ofSeconds(30), 1200, () -> top.readHintsCount() >= 0);

        int before = top.readHintsCount();
        System.out.println("Hints before: " + before);

        if (before == 4) {
            assertEquals(4, before);
            return;
        }

        if (before > 4) {
            fail("Unexpected hints value: " + before + " (expected <= 4)");
        }

        AlchemyHintsPage hints = new AlchemyHintsPage(driver);
        hints.openFromTopPlus();
        hints.watchAdUntilHintsBecome4();

        int after = top.readHintsCount();
        System.out.println("Hints after: " + after);
        assertEquals(4, after);
    }
}