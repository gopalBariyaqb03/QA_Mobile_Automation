package utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.util.Collections;



public class CommonActions {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CommonActions(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ThreadLocal counter so each test thread maintains its own step count
    private static ThreadLocal<Integer> stepCounter = ThreadLocal.withInitial(() -> 1);

    // ================== EXISTING METHODS (keeping your current implementation) ==================

    // Pause method (milliseconds)
    public static void pause(int seconds) {
        try {
            Thread.sleep(seconds * 1000);  // convert sec → ms
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void logPrint(String message) {
        if (message.toLowerCase().startsWith("step")) {
            int step = stepCounter.get();
            String[] msg = message.split("::");
            String stepMessage = msg.length > 1 ? msg[1].trim() : message;
            String formatted = step + ". " + stepMessage;
            Reporter.log("<br>" + formatted, true);
            System.out.println(formatted);
            stepCounter.set(step + 1);
        } else {
            Reporter.log("<br>Message: " + message, true);
            System.out.println("Message: " + message);
        }
    }

    public static void resetStepCounter() {
        stepCounter.set(1);
    }

    // Basic Actions
    public void click(By locator) {
        try {
            waitForElement(locator);
            WebElement element = driver.findElement(locator);

            // Try normal click first
            element.click();
            System.out.println("✅ Clicked on element (standard): " + locator);

        } catch (Exception e) {
            System.out.println("⚠️ Standard click failed on: " + locator + " | Error: " + e.getMessage());

            try {
                // Retry using W3C Actions (tap by coordinates)
                WebElement element = driver.findElement(locator);
                int x = element.getRect().getX() + (element.getRect().getWidth() / 2);
                int y = element.getRect().getY() + (element.getRect().getHeight() / 2);

                PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
                Sequence tap = new Sequence(finger, 1)
                        .addAction(finger.createPointerMove(Duration.ZERO,
                                PointerInput.Origin.viewport(), x, y))
                        .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                        .addAction(new Pause(finger, Duration.ofMillis(200)))
                        .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

                driver.perform(Collections.singletonList(tap));

                System.out.println("✅ Clicked on element (W3C Actions tap): " + locator);

            } catch (Exception ex) {
                System.out.println("❌ Both standard click and W3C Actions tap failed on: " + locator + " | Error: " + ex.getMessage());
                throw ex;
            }
        }
    }

    public void type(By locator, String text) {
        try {
            waitForElement(locator);
            WebElement element = driver.findElement(locator);
            element.clear();
            element.sendKeys(text);
            System.out.println("✅ Typed text '" + text + "' in element: " + locator);
        } catch (Exception e) {
            System.out.println("❌ Failed to type in element: " + locator + " - " + e.getMessage());
            throw e;
        }
    }

    public String getText(By locator) {
        try {
            waitForElement(locator);
            String text = driver.findElement(locator).getText();
            System.out.println("✅ Got text '" + text + "' from element: " + locator);
            return text;
        } catch (Exception e) {
            System.out.println("❌ Failed to get text from element: " + locator + " - " + e.getMessage());
            throw e;
        }
    }

    // Wait Methods
    public void waitForElement(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void waitForElementToBeClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForElementToBeVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return null;
    }

    public void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Element State Methods
    public boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementSelected(By locator) {
        try {
            return driver.findElement(locator).isSelected();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementPresent(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty();
    }
    // Mobile Specific Actions
    public void scrollDown() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);

        TouchAction touchAction = new TouchAction(driver);
        touchAction.press(PointOption.point(startX, startY))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
                .moveTo(PointOption.point(startX, endY))
                .release()
                .perform();
        System.out.println("✅ Scrolled down");
    }

    public void scrollUp() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.2);
        int endY = (int) (size.height * 0.8);

        TouchAction touchAction = new TouchAction(driver);
        touchAction.press(PointOption.point(startX, startY))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
                .moveTo(PointOption.point(startX, endY))
                .release()
                .perform();
        System.out.println("✅ Scrolled up");
    }

    public void swipeLeft() {
        Dimension size = driver.manage().window().getSize();
        int startX = (int) (size.width * 0.8);
        int endX = (int) (size.width * 0.2);
        int y = size.height / 2;

        TouchAction touchAction = new TouchAction(driver);
        touchAction.press(PointOption.point(startX, y))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
                .moveTo(PointOption.point(endX, y))
                .release()
                .perform();
        System.out.println("✅ Swiped left");
    }

    public void swipeRight() {
        Dimension size = driver.manage().window().getSize();
        int startX = (int) (size.width * 0.2);
        int endX = (int) (size.width * 0.8);
        int y = size.height / 2;

        TouchAction touchAction = new TouchAction(driver);
        touchAction.press(PointOption.point(startX, y))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
                .moveTo(PointOption.point(endX, y))
                .release()
                .perform();
        System.out.println("✅ Swiped right");
    }

    public void tap(int x, int y) {
        TouchAction touchAction = new TouchAction(driver);
        touchAction.tap(PointOption.point(x, y)).perform();
        System.out.println("✅ Tapped at coordinates: (" + x + ", " + y + ")");
    }

    public void longPress(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            TouchAction touchAction = new TouchAction(driver);
            touchAction.longPress(PointOption.point(element.getLocation().x, element.getLocation().y))
                    .release()
                    .perform();
            System.out.println("✅ Long pressed on element: " + locator);
        } catch (Exception e) {
            System.out.println("❌ Failed to long press: " + e.getMessage());
            throw e;
        }
    }

    // Advanced Methods
    public void scrollToElement(By locator) {
        int maxScrolls = 10;
        boolean isFound = false;

        for (int i = 0; i < maxScrolls; i++) {
            try {
                WebElement element = driver.findElement(locator);

                if (element.isDisplayed()) {
                    System.out.println("✅ Found element after scroll: " + locator);
                    isFound = true;
                    click(locator);
                    break;
                }
            } catch (Exception e) {
                try {
                    driver.findElement(AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollForward()"));
                    Thread.sleep(10);
                } catch (Exception scrollErr) {
                    System.out.println("⚠️ Scroll failed at attempt " + (i + 1) + ": " + scrollErr.getMessage());
                }
            }
        }

        if (!isFound) {
            System.out.println("❌ Could not find element after " + maxScrolls + " scroll attempts: " + locator);
        }
    }


    public void hideKeyboard() {
        try {
            if (driver.isKeyboardShown()) {
                driver.hideKeyboard();
                System.out.println("✅ Keyboard hidden");
            }
        } catch (Exception e) {
            System.out.println("❌ Failed to hide keyboard: " + e.getMessage());
        }
    }

    public void goBack() {
        try {
            driver.navigate().back();
            System.out.println("✅ Navigated back");
        } catch (Exception e) {
            System.out.println("❌ Failed to navigate back: " + e.getMessage());
        }
    }

    // List and Multiple Elements
    public List<WebElement> getElements(By locator) {
        try {
            waitForElement(locator);
            return driver.findElements(locator);
        } catch (Exception e) {
            System.out.println("❌ Failed to get elements: " + locator + " - " + e.getMessage());
            throw e;
        }
    }

    public int getElementCount(By locator) {
        return getElements(locator).size();
    }

    // App State Methods
    public void bringAppToForeground() {
        driver.activateApp("com.streefi.vendor");
    }

    public void sendAppToBackground(Duration duration) {
        driver.runAppInBackground(duration);
    }

    // Wait with custom timeout
    public void waitForElementWithTimeout(By locator, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        customWait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // ================== NEW ENHANCED METHODS ==================

    // **1. ENHANCED SCROLLING METHODS**

    /**
     * Scroll to element using text content
     *
     * @param text - Text to search for while scrolling
     */
    public void scrollToElementByText(String text) {
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))" +
                            ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))"));
            System.out.println("✅ Scrolled to element with text: " + text);
        } catch (Exception e) {
            System.out.println("❌ Failed to scroll to element with text: " + text + " - " + e.getMessage());
        }
    }

    /**
     * Scroll in a specific container/view
     *
     * @param containerLocator - Locator of the scrollable container
     * @param direction        - "up", "down", "left", "right"
     */
    public void scrollInContainer(By containerLocator, String direction) {
        try {
            WebElement container = driver.findElement(containerLocator);
            Point location = container.getLocation();
            Dimension size = container.getSize();

            int centerX = location.x + size.width / 2;
            int centerY = location.y + size.height / 2;

            TouchAction touchAction = new TouchAction(driver);

            switch (direction.toLowerCase()) {
                case "down":
                    touchAction.press(PointOption.point(centerX, centerY + size.height / 4))
                            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
                            .moveTo(PointOption.point(centerX, centerY - size.height / 4))
                            .release().perform();
                    break;
                case "up":
                    touchAction.press(PointOption.point(centerX, centerY - size.height / 4))
                            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
                            .moveTo(PointOption.point(centerX, centerY + size.height / 4))
                            .release().perform();
                    break;
                case "left":
                    touchAction.press(PointOption.point(centerX + size.width / 4, centerY))
                            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
                            .moveTo(PointOption.point(centerX - size.width / 4, centerY))
                            .release().perform();
                    break;
                case "right":
                    touchAction.press(PointOption.point(centerX - size.width / 4, centerY))
                            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
                            .moveTo(PointOption.point(centerX + size.width / 4, centerY))
                            .release().perform();
                    break;
            }
            System.out.println("✅ Scrolled " + direction + " in container");
        } catch (Exception e) {
            System.out.println("❌ Failed to scroll in container: " + e.getMessage());
        }
    }

    // **2. GESTURE METHODS**

    /**
     * Perform pinch to zoom in
     */
    public void pinchToZoomIn() {
        try {
            Dimension size = driver.manage().window().getSize();
            int centerX = size.width / 2;
            int centerY = size.height / 2;

            TouchAction finger1 = new TouchAction(driver);
            TouchAction finger2 = new TouchAction(driver);

            finger1.press(PointOption.point(centerX - 50, centerY))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                    .moveTo(PointOption.point(centerX - 150, centerY))
                    .release();

            finger2.press(PointOption.point(centerX + 50, centerY))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                    .moveTo(PointOption.point(centerX + 150, centerY))
                    .release();

            System.out.println("✅ Pinch to zoom in performed");
        } catch (Exception e) {
            System.out.println("❌ Failed to pinch zoom in: " + e.getMessage());
        }
    }

    /**
     * Perform pinch to zoom out
     */
    public void pinchToZoomOut() {
        try {
            Dimension size = driver.manage().window().getSize();
            int centerX = size.width / 2;
            int centerY = size.height / 2;

            TouchAction finger1 = new TouchAction(driver);
            TouchAction finger2 = new TouchAction(driver);

            finger1.press(PointOption.point(centerX - 150, centerY))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                    .moveTo(PointOption.point(centerX - 50, centerY))
                    .release();

            finger2.press(PointOption.point(centerX + 150, centerY))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                    .moveTo(PointOption.point(centerX + 50, centerY))
                    .release();

            System.out.println("✅ Pinch to zoom out performed");
        } catch (Exception e) {
            System.out.println("❌ Failed to pinch zoom out: " + e.getMessage());
        }
    }

    /**
     * Double tap on an element
     *
     * @param locator - Element to double tap
     */
    public void doubleTap(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            TouchAction touchAction = new TouchAction(driver);

            touchAction.tap(PointOption.point(element.getLocation().x, element.getLocation().y))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(100)))
                    .tap(PointOption.point(element.getLocation().x, element.getLocation().y))
                    .perform();

            System.out.println("✅ Double tapped on element: " + locator);
        } catch (Exception e) {
            System.out.println("❌ Failed to double tap: " + e.getMessage());
        }
    }

    // **3. ADVANCED ELEMENT INTERACTIONS**

    /**
     * Drag and drop from source to target element
     *
     * @param sourceLocator - Source element
     * @param targetLocator - Target element
     */
    public void dragAndDrop(By sourceLocator, By targetLocator) {
        try {
            WebElement source = driver.findElement(sourceLocator);
            WebElement target = driver.findElement(targetLocator);

            TouchAction touchAction = new TouchAction(driver);
            touchAction.longPress(PointOption.point(source.getLocation().x, source.getLocation().y))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(2)))
                    .moveTo(PointOption.point(target.getLocation().x, target.getLocation().y))
                    .release()
                    .perform();

            System.out.println("✅ Dragged from " + sourceLocator + " to " + targetLocator);
        } catch (Exception e) {
            System.out.println("❌ Failed to drag and drop: " + e.getMessage());
        }
    }

    /**
     * Swipe element in specific direction
     *
     * @param locator   - Element to swipe
     * @param direction - "left", "right", "up", "down"
     */
    public void swipeElement(By locator, String direction) {
        try {
            WebElement element = driver.findElement(locator);
            Point location = element.getLocation();
            Dimension size = element.getSize();

            int centerX = location.x + size.width / 2;
            int centerY = location.y + size.height / 2;

            TouchAction touchAction = new TouchAction(driver);

            switch (direction.toLowerCase()) {
                case "left":
                    touchAction.press(PointOption.point(centerX + size.width / 4, centerY))
                            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                            .moveTo(PointOption.point(centerX - size.width / 4, centerY))
                            .release().perform();
                    break;
                case "right":
                    touchAction.press(PointOption.point(centerX - size.width / 4, centerY))
                            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                            .moveTo(PointOption.point(centerX + size.width / 4, centerY))
                            .release().perform();
                    break;
                case "up":
                    touchAction.press(PointOption.point(centerX, centerY + size.height / 4))
                            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                            .moveTo(PointOption.point(centerX, centerY - size.height / 4))
                            .release().perform();
                    break;
                case "down":
                    touchAction.press(PointOption.point(centerX, centerY - size.height / 4))
                            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                            .moveTo(PointOption.point(centerX, centerY + size.height / 4))
                            .release().perform();
                    break;
            }
            System.out.println("✅ Swiped element " + direction);
        } catch (Exception e) {
            System.out.println("❌ Failed to swipe element: " + e.getMessage());
        }
    }

    // **4. DEVICE SPECIFIC ACTIONS**

    /**
     * Press Android hardware keys
     *
     * @param key - Android key to press (BACK, HOME, MENU, etc.)
     */
    public void pressKey(AndroidKey key) {
        try {
            driver.pressKey(new KeyEvent(key));
            System.out.println("✅ Pressed key: " + key.name());
        } catch (Exception e) {
            System.out.println("❌ Failed to press key: " + e.getMessage());
        }
    }

    /**
     * Set device orientation
     *
     * @param orientation - "LANDSCAPE" or "PORTRAIT"
     */
    public void setOrientation(String orientation) {
        try {
            if (orientation.equalsIgnoreCase("LANDSCAPE")) {
                driver.rotate(org.openqa.selenium.ScreenOrientation.LANDSCAPE);
            } else {
                driver.rotate(org.openqa.selenium.ScreenOrientation.PORTRAIT);
            }
            System.out.println("✅ Set orientation to: " + orientation);
        } catch (Exception e) {
            System.out.println("❌ Failed to set orientation: " + e.getMessage());
        }
    }

    /**
     * Get current device orientation
     *
     * @return Current orientation as string
     */
    public String getOrientation() {
        try {
            String orientation = driver.getOrientation().toString();
            System.out.println("✅ Current orientation: " + orientation);
            return orientation;
        } catch (Exception e) {
            System.out.println("❌ Failed to get orientation: " + e.getMessage());
            return "";
        }
    }

    // **5. ENHANCED WAIT METHODS**

    /**
     * Wait for text to be present in element
     *
     * @param locator - Element locator
     * @param text    - Text to wait for
     */
    public void waitForTextInElement(By locator, String text) {
        try {
            wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
            System.out.println("✅ Text '" + text + "' found in element");
        } catch (Exception e) {
            System.out.println("❌ Text not found in element: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Wait for element attribute to have specific value
     *
     * @param locator   - Element locator
     * @param attribute - Attribute name
     * @param value     - Expected value
     */
    public void waitForAttributeValue(By locator, String attribute, String value) {
        try {
            wait.until(ExpectedConditions.attributeToBe(locator, attribute, value));
            System.out.println("✅ Attribute '" + attribute + "' has value '" + value + "'");
        } catch (Exception e) {
            System.out.println("❌ Attribute value not matched: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Wait for element to be stale (removed from DOM)
     *
     * @param element - WebElement that should become stale
     */
    public void waitForElementToBeStale(WebElement element) {
        try {
            wait.until(ExpectedConditions.stalenessOf(element));
            System.out.println("✅ Element became stale");
        } catch (Exception e) {
            System.out.println("❌ Element did not become stale: " + e.getMessage());
            throw e;
        }
    }

    // **6. ELEMENT ATTRIBUTE METHODS**

    /**
     * Get element attribute value
     *
     * @param locator   - Element locator
     * @param attribute - Attribute name
     * @return Attribute value
     */
    public String getElementAttribute(By locator, String attribute) {
        try {
            WebElement element = driver.findElement(locator);
            String value = element.getAttribute(attribute);
            System.out.println("✅ Got attribute '" + attribute + "' value: " + value);
            return value;
        } catch (Exception e) {
            System.out.println("❌ Failed to get attribute: " + e.getMessage());
            return "";
        }
    }

    /**
     * Get element CSS property value
     *
     * @param locator  - Element locator
     * @param property - CSS property name
     * @return Property value
     */
    public String getElementCssProperty(By locator, String property) {
        try {
            WebElement element = driver.findElement(locator);
            String value = element.getCssValue(property);
            System.out.println("✅ Got CSS property '" + property + "' value: " + value);
            return value;
        } catch (Exception e) {
            System.out.println("❌ Failed to get CSS property: " + e.getMessage());
            return "";
        }
    }

    /**
     * Get element size
     *
     * @param locator - Element locator
     * @return Dimension object with width and height
     */
    public Dimension getElementSize(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            Dimension size = element.getSize();
            System.out.println("✅ Element size: " + size.width + "x" + size.height);
            return size;
        } catch (Exception e) {
            System.out.println("❌ Failed to get element size: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get element location
     *
     * @param locator - Element locator
     * @return Point object with x and y coordinates
     */
    public Point getElementLocation(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            Point location = element.getLocation();
            System.out.println("✅ Element location: (" + location.x + ", " + location.y + ")");
            return location;
        } catch (Exception e) {
            System.out.println("❌ Failed to get element location: " + e.getMessage());
            return null;
        }
    }

    // **7. CONTEXT SWITCHING METHODS**

    /**
     * Switch to WebView context
     */
    public void switchToWebView() {
        try {
            Set<String> contexts = driver.getContextHandles();
            for (String context : contexts) {
                if (context.contains("WEBVIEW")) {
                    driver.context(context);
                    System.out.println("✅ Switched to WebView context: " + context);
                    return;
                }
            }
            System.out.println("⚠️ No WebView context found");
        } catch (Exception e) {
            System.out.println("❌ Failed to switch to WebView: " + e.getMessage());
        }
    }

    /**
     * Switch to Native app context
     */
    public void switchToNativeApp() {
        try {
            driver.context("NATIVE_APP");
            System.out.println("✅ Switched to Native App context");
        } catch (Exception e) {
            System.out.println("❌ Failed to switch to Native App: " + e.getMessage());
        }
    }

    /**
     * Get all available contexts
     *
     * @return Set of context names
     */
    public Set<String> getAllContexts() {
        try {
            Set<String> contexts = driver.getContextHandles();
            System.out.println("✅ Available contexts: " + contexts);
            return contexts;
        } catch (Exception e) {
            System.out.println("❌ Failed to get contexts: " + e.getMessage());
            return null;
        }
    }

    // **8. APP MANAGEMENT METHODS**

    /**
     * Install app from APK path
     *
     * @param appPath - Path to APK file
     */
    public void installApp(String appPath) {
        try {
            driver.installApp(appPath);
            System.out.println("✅ App installed from: " + appPath);
        } catch (Exception e) {
            System.out.println("❌ Failed to install app: " + e.getMessage());
        }
    }

    /**
     * Remove/uninstall app
     *
     * @param bundleId - App bundle identifier
     */
    public void removeApp(String bundleId) {
        try {
            driver.removeApp(bundleId);
            System.out.println("✅ App removed: " + bundleId);
        } catch (Exception e) {
            System.out.println("❌ Failed to remove app: " + e.getMessage());
        }
    }

    public void clickWhenVisible(By locator, int maxWaitTimeInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxWaitTimeInSeconds));
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.click();
            System.out.println("Clicked on element: " + locator.toString());
        } catch (TimeoutException e) {
            System.out.println("Element not visible within " + maxWaitTimeInSeconds + " seconds: " + locator.toString());
            throw e;
        }
    }

    private String getFormattedDate(int daysToAdd) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, daysToAdd);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.ENGLISH);
        return sdf.format(calendar.getTime());
    }

    // Select Today
    public String selectToday() {
        String today = getFormattedDate(0);
        String todayxpath = "//android.view.View[@content-desc=\"" + today + "\"]";
        System.out.println("✅ Selected Today: " + today);
        return todayxpath;
    }

    // Select Tomorrow
    public String selectTomorrow() {
        String tomorrow = getFormattedDate(1);
        String tomorrowxpath = "//android.view.View[@content-desc=\"" + tomorrow + "\"]";
        System.out.println("✅ Selected Tomorrow: " + tomorrow);
        return tomorrowxpath;
    }

    // Select Day After Tomorrow (+2)
        public String selectDayAfterTomorrow() {
        String dayAfterTomorrow = getFormattedDate(2);
        String dayAfterTomorrowxpath = "//android.view.View[@content-desc=\"" + dayAfterTomorrow + "\"]";
        System.out.println("✅ Selected Day After Tomorrow: " + dayAfterTomorrow);
        return dayAfterTomorrowxpath;
    }


    public void assertToaster(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            WebElement toastMsg = (WebElement) wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath(value))
            );
            Assert.assertTrue(toastMsg.isDisplayed(), "❌ Toast not displayed!");

            System.out.println("✅ Toast displayed: " + toastMsg.getText());
        } catch (Exception e)
        {
            Assert.fail("❌ Toast did not appear!");

        }
    }

    public void clearField(String xpath, String message) {
        try {
            By locator = By.xpath(xpath);
            waitForElementToBeVisible(locator);
            driver.findElement(locator).clear();
            logPrint(message);
        } catch (Exception e) {
            logPrint("Unable to clear field: " + xpath + " - " + e.getMessage());
        }
    }


}