// src/test/java/util/ChromeFactory.java   (đặt tên package không trùng package của Restauren)
package testutil;

import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeFactory {
    public static ChromeOptions apply(ChromeOptions o) {
        o.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--window-size=1920,1080");
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            o.addArguments("--headless=new");
        }
        return o;
    }
}