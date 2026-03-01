package pages;

import core.BoundsUtil;
import core.Gestures;
import core.Waits;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;

import java.util.List;

public class TopHintsWidget {

    private final AndroidDriver driver;

    public TopHintsWidget(AndroidDriver driver) {
        this.driver = driver;
    }

    private WebElement findHintsContainer() {
        List<WebElement> candidates = driver.findElements(By.xpath("//*[@class='android.view.View' and @clickable='true']"));

        WebElement best = null;
        int bestScore = Integer.MIN_VALUE;

        for (WebElement el : candidates) {
            String b = el.getAttribute("bounds");
            if (b == null || b.isBlank()) continue;

            int[] p = BoundsUtil.parse(b);
            int x1 = p[0], y1 = p[1], x2 = p[2], y2 = p[3];

            int w = x2 - x1;
            int h = y2 - y1;

            if (y1 < 120 || y1 > 520) continue;

            if (x1 > 420) continue;

            if (w < 180 || w > 520) continue;
            if (h < 80 || h > 220) continue;

            int score = 0;
            score += (700 - x1);
            score += (700 - y1);
            score += (300 - Math.abs(w - 292));
            score += (200 - Math.abs(h - 126));

            if (score > bestScore) {
                bestScore = score;
                best = el;
            }
        }

        if (best == null) {
            throw new AssertionError("Hints container not found (top-left clickable view).");
        }
        return best;
    }

    public void tapPlus() {
        Waits.sleep(800);

        WebElement container = findHintsContainer();
        int[] p = BoundsUtil.parse(container.getAttribute("bounds"));
        int x1 = p[0], y1 = p[1], x2 = p[2], y2 = p[3];

        int w = x2 - x1;
        int h = y2 - y1;

        int tapX = x1 + (int) Math.round(w * 0.85);
        int tapY = y1 + (int) Math.round(h * 0.50);

        Gestures.tap(driver, tapX, tapY);
        Waits.sleep(700);
    }


    public int readHintsCount() {
        try {
            List<WebElement> textViews = driver.findElements(By.xpath("//*[@class='android.widget.TextView']"));
            for (WebElement el : textViews) {
                String text = el.getText();
                if (text != null && text.matches("\\d+")) {
                    String bounds = el.getAttribute("bounds");
                    if (bounds == null || bounds.isBlank()) continue;
                    int[] b = BoundsUtil.parse(bounds);

                    if (b[1] < 520) return Integer.parseInt(text);
                }
            }
            return -1;
        } catch (WebDriverException e) {
            return -1;
        }
    }
}