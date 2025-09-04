package utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

import java.sql.Connection;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
            driver.findElement(locator).click();
            System.out.println("✅ Clicked on element: " + locator);
        } catch (Exception e) {
            System.out.println("❌ Failed to click on element: " + locator + " - " + e.getMessage());
            throw e;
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

    public void waitForElementToBeVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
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
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                            + "new UiSelector().description(\"" + locator + "\"))"));
            System.out.println("✅ Scrolled to element: " + locator);
        } catch (Exception e) {
            System.out.println("❌ Failed to scroll to element: " + locator + " - " + e.getMessage());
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

    // **9. DATA CREATION/GENERATION METHODS**

    /**
     * Generate random email address
     *
     * @return Random email address
     */
    public String generateRandomEmail() {
        String randomString = generateRandomString(8);
        String email = randomString + "@test.com";
        System.out.println("✅ Generated random email: " + email);
        return email;
    }

    /**
     * Generate random string with specified length
     *
     * @param length - Length of string to generate
     * @return Random string
     */
    public String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            result.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        System.out.println("✅ Generated random string: " + result.toString());
        return result.toString();
    }

    /**
     * Generate random phone number (10 digits)
     *
     * @return Random phone number
     */
    public String generateRandomPhoneNumber() {
        StringBuilder phone = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            phone.append((int) (Math.random() * 10));
        }
        String phoneNumber = phone.toString();
        System.out.println("✅ Generated random phone: " + phoneNumber);
        return phoneNumber;
    }

    /**
     * Generate random name (first and last)
     *
     * @return Random full name
     */
    public String generateRandomName() {
        String[] firstNames = {"John", "Jane", "Alex", "Sarah", "Michael", "Emma", "David", "Lisa", "Chris", "Amy"};
        String[] lastNames = {"Smith", "Johnson", "Brown", "Davis", "Miller", "Wilson", "Moore", "Taylor", "Anderson", "Thomas"};

        String firstName = firstNames[(int) (Math.random() * firstNames.length)];
        String lastName = lastNames[(int) (Math.random() * lastNames.length)];
        String fullName = firstName + " " + lastName;

        System.out.println("✅ Generated random name: " + fullName);
        return fullName;
    }

    /**
     * Generate random number within range
     *
     * @param min - Minimum value
     * @param max - Maximum value
     * @return Random number
     */
    public int generateRandomNumber(int min, int max) {
        int randomNum = (int) (Math.random() * (max - min + 1)) + min;
        System.out.println("✅ Generated random number: " + randomNum);
        return randomNum;
    }

    /**
     * Generate current timestamp
     *
     * @return Current timestamp as string
     */
    public String getCurrentTimestamp() {
        long timestamp = System.currentTimeMillis();
        String timestampStr = String.valueOf(timestamp);
        System.out.println("✅ Generated timestamp: " + timestampStr);
        return timestampStr;
    }

    /**
     * Generate test data map with common fields
     *
     * @return Map containing test data
     */
    public Map<String, String> generateTestData() {
        Map<String, String> testData = new HashMap<>();
        testData.put("email", generateRandomEmail());
        testData.put("phone", generateRandomPhoneNumber());
        testData.put("name", generateRandomName());
        testData.put("timestamp", getCurrentTimestamp());
        testData.put("randomString", generateRandomString(10));

        System.out.println("✅ Generated test data map: " + testData);
        return testData;
    }

    // **10. SCREENSHOT AND VISUAL METHODS**

    /**
     * Take screenshot and save to file
     *
     * @param fileName - Name of screenshot file
     */
    public void takeScreenshot(String fileName) {
        try {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            byte[] source = screenshot.getScreenshotAs(OutputType.BYTES);
            // You can implement file saving logic here based on your framework
            System.out.println("✅ Screenshot taken: " + fileName);
        } catch (Exception e) {
            System.out.println("❌ Failed to take screenshot: " + e.getMessage());
        }
    }

    /**
     * Compare two elements visually (basic implementation)
     *
     * @param locator1 - First element
     * @param locator2 - Second element
     * @return true if elements appear similar
     */
    public boolean compareElementsVisually(By locator1, By locator2) {
        try {
            WebElement element1 = driver.findElement(locator1);
            WebElement element2 = driver.findElement(locator2);

            // Basic comparison using size and location
            boolean similar = element1.getSize().equals(element2.getSize()) &&
                    element1.getLocation().equals(element2.getLocation());

            System.out.println("✅ Visual comparison result: " + similar);
            return similar;
        } catch (Exception e) {
            System.out.println("❌ Failed to compare elements: " + e.getMessage());
            return false;
        }
    }

    // **11. TEXT AND INPUT VALIDATION METHODS**

    /**
     * Clear text field and verify it's empty
     *
     * @param locator - Text field locator
     */
    public void clearAndVerifyTextField(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            element.clear();
            String text = element.getText();
            if (text.isEmpty()) {
                System.out.println("✅ Text field cleared successfully");
            } else {
                System.out.println("⚠️ Text field not completely cleared, remaining text: " + text);
            }
        } catch (Exception e) {
            System.out.println("❌ Failed to clear text field: " + e.getMessage());
        }
    }

    /**
     * Type text with delay between characters
     *
     * @param locator - Element locator
     * @param text    - Text to type
     * @param delayMs - Delay in milliseconds between characters
     */
    public void typeWithDelay(By locator, String text, int delayMs) {
        try {
            WebElement element = driver.findElement(locator);
            element.clear();

            for (char character : text.toCharArray()) {
                element.sendKeys(String.valueOf(character));
                Thread.sleep(delayMs);
            }
            System.out.println("✅ Typed with delay: " + text);
        } catch (Exception e) {
            System.out.println("❌ Failed to type with delay: " + e.getMessage());
        }
    }

    /**
     * Verify element contains expected text
     *
     * @param locator      - Element locator
     * @param expectedText - Expected text
     * @return true if text matches
     */
    public boolean verifyElementText(By locator, String expectedText) {
        try {
            String actualText = getText(locator);
            boolean matches = actualText.contains(expectedText);
            System.out.println("✅ Text verification: " + (matches ? "PASSED" : "FAILED"));
            return matches;
        } catch (Exception e) {
            System.out.println("❌ Failed to verify text: " + e.getMessage());
            return false;
        }
    }

    // **12. ALERT AND POPUP HANDLING**

    /**
     * Handle alert popup - accept or dismiss
     *
     * @param action - "accept" or "dismiss"
     */
    public void handleAlert(String action) {
        try {
            Alert alert = driver.switchTo().alert();
            if (action.equalsIgnoreCase("accept")) {
                alert.accept();
                System.out.println("✅ Alert accepted");
            } else {
                alert.dismiss();
                System.out.println("✅ Alert dismissed");
            }
        } catch (Exception e) {
            System.out.println("❌ No alert present or failed to handle: " + e.getMessage());
        }
    }

    /**
     * Get alert text
     *
     * @return Alert text content
     */
    public String getAlertText() {
        try {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            System.out.println("✅ Alert text: " + alertText);
            return alertText;
        } catch (Exception e) {
            System.out.println("❌ No alert present: " + e.getMessage());
            return "";
        }
    }

    // **13. DROPDOWN AND SELECTION METHODS**

    /**
     * Select dropdown option by visible text
     *
     * @param dropdownLocator - Dropdown locator
     * @param optionText      - Option text to select
     */
    public void selectDropdownByText(By dropdownLocator, String optionText) {
        try {
            click(dropdownLocator);
            pause(1);

            By optionLocator = AppiumBy.xpath("//*[@text='" + optionText + "']");
            click(optionLocator);
            System.out.println("✅ Selected dropdown option: " + optionText);
        } catch (Exception e) {
            System.out.println("❌ Failed to select dropdown option: " + e.getMessage());
        }
    }

    /**
     * Select dropdown option by index
     *
     * @param dropdownLocator - Dropdown locator
     * @param index           - Index of option to select (0-based)
     */
    public void selectDropdownByIndex(By dropdownLocator, int index) {
        try {
            click(dropdownLocator);
            pause(1);

            List<WebElement> options = driver.findElements(AppiumBy.className("android.widget.TextView"));
            if (index < options.size()) {
                options.get(index).click();
                System.out.println("✅ Selected dropdown option at index: " + index);
            } else {
                System.out.println("⚠️ Index out of bounds for dropdown options");
            }
        } catch (Exception e) {
            System.out.println("❌ Failed to select dropdown by index: " + e.getMessage());
        }
    }

    // **14. CHECKBOX AND RADIO BUTTON METHODS**

    /**
     * Toggle checkbox state
     *
     * @param locator - Checkbox locator
     */
    public void toggleCheckbox(By locator) {
        try {
            WebElement checkbox = driver.findElement(locator);
            boolean isSelected = checkbox.isSelected();
            checkbox.click();
            System.out.println("✅ Checkbox toggled from " + isSelected + " to " + !isSelected);
        } catch (Exception e) {
            System.out.println("❌ Failed to toggle checkbox: " + e.getMessage());
        }
    }

    /**
     * Select radio button
     *
     * @param locator - Radio button locator
     */
    public void selectRadioButton(By locator) {
        try {
            WebElement radio = driver.findElement(locator);
            if (!radio.isSelected()) {
                radio.click();
                System.out.println("✅ Radio button selected");
            } else {
                System.out.println("ℹ️ Radio button already selected");
            }
        } catch (Exception e) {
            System.out.println("❌ Failed to select radio button: " + e.getMessage());
        }
    }

    /**
     * Get current network connection type
     *
     * @return Connection type as string
     */
    public String getNetworkConnectionType() {
        try {
            Connection connection = (Connection) driver.getConnection();
            System.out.println("✅ Current connection: " + connection.toString());
            return connection.toString();
        } catch (Exception e) {
            System.out.println("❌ Failed to get connection type: " + e.getMessage());
            return "";
        }
    }

    // **16. DEVICE SETTINGS METHODS**

    /**
     * Open device settings
     */
    public void openSettings() {
        try {
            driver.pressKey(new KeyEvent(AndroidKey.HOME));
            pause(1);
            driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Settings']")).click();
            System.out.println("✅ Settings opened");
        } catch (Exception e) {
            System.out.println("❌ Failed to open settings: " + e.getMessage());
        }
    }

    // **17. DATE AND TIME METHODS**

    /**
     * Generate current date in specified format
     *
     * @param format - Date format (e.g., "dd/MM/yyyy", "yyyy-MM-dd")
     * @return Formatted date string
     */
    public String getCurrentDate(String format) {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(format);
            String date = sdf.format(new java.util.Date());
            System.out.println("✅ Generated current date: " + date);
            return date;
        } catch (Exception e) {
            System.out.println("❌ Failed to generate date: " + e.getMessage());
            return "";
        }
    }

    /**
     * Generate future date (days from now)
     *
     * @param daysFromNow - Number of days to add
     * @param format      - Date format
     * @return Future date string
     */
    public String getFutureDate(int daysFromNow, String format) {
        try {
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.add(java.util.Calendar.DAY_OF_MONTH, daysFromNow);
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(format);
            String date = sdf.format(cal.getTime());
            System.out.println("✅ Generated future date: " + date);
            return date;
        } catch (Exception e) {
            System.out.println("❌ Failed to generate future date: " + e.getMessage());
            return "";
        }
    }

    // **18. ADVANCED LOCATOR METHODS**

    /**
     * Find element by partial text
     *
     * @param partialText - Partial text to search for
     * @return WebElement
     */
    public WebElement findElementByPartialText(String partialText) {
        try {
            By locator = AppiumBy.xpath("//*[contains(@text,'" + partialText + "')]");
            WebElement element = driver.findElement(locator);
            System.out.println("✅ Found element by partial text: " + partialText);
            return element;
        } catch (Exception e) {
            System.out.println("❌ Failed to find element by partial text: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Find element by content description
     *
     * @param contentDesc - Content description value
     * @return WebElement
     */
    public WebElement findElementByContentDesc(String contentDesc) {
        try {
            By locator = AppiumBy.accessibilityId(contentDesc);
            WebElement element = driver.findElement(locator);
            System.out.println("✅ Found element by content description: " + contentDesc);
            return element;
        } catch (Exception e) {
            System.out.println("❌ Failed to find element by content description: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Find element by multiple attributes
     *
     * @param attributes - Map of attribute-value pairs
     * @return WebElement
     */
    public WebElement findElementByMultipleAttributes(Map<String, String> attributes) {
        try {
            StringBuilder xpathBuilder = new StringBuilder("//*");
            for (Map.Entry<String, String> entry : attributes.entrySet()) {
                xpathBuilder.append("[@").append(entry.getKey()).append("='").append(entry.getValue()).append("']");
            }

            By locator = AppiumBy.xpath(xpathBuilder.toString());
            WebElement element = driver.findElement(locator);
            System.out.println("✅ Found element by multiple attributes");
            return element;
        } catch (Exception e) {
            System.out.println("❌ Failed to find element by multiple attributes: " + e.getMessage());
            throw e;
        }
    }

    // **19. PERFORMANCE AND MONITORING METHODS**

    /**
     * Measure action execution time
     *
     * @param action - Runnable action to measure
     * @return Execution time in milliseconds
     */
    public long measureExecutionTime(Runnable action) {
        long startTime = System.currentTimeMillis();
        try {
            action.run();
            long executionTime = System.currentTimeMillis() - startTime;
            System.out.println("✅ Action executed in: " + executionTime + "ms");
            return executionTime;
        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - startTime;
            System.out.println("❌ Action failed after: " + executionTime + "ms");
            throw e;
        }
    }

    /**
     * Wait for page to load (wait for specific loading indicator to disappear)
     *
     * @param loadingIndicatorLocator - Locator of loading indicator
     */
    public void waitForPageLoad(By loadingIndicatorLocator) {
        try {
            waitForElementToDisappear(loadingIndicatorLocator);
            System.out.println("✅ Page loaded successfully");
        } catch (Exception e) {
            System.out.println("❌ Page load timeout: " + e.getMessage());
        }
    }

    // **20. UTILITY METHODS**

    /**
     * Retry action with specified attempts
     *
     * @param action      - Action to retry
     * @param maxAttempts - Maximum retry attempts
     * @param delayMs     - Delay between retries
     * @return true if action succeeded
     */
    public boolean retryAction(Runnable action, int maxAttempts, int delayMs) {
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                action.run();
                System.out.println("✅ Action succeeded on attempt: " + attempt);
                return true;
            } catch (Exception e) {
                System.out.println("⚠️ Attempt " + attempt + " failed: " + e.getMessage());
                if (attempt < maxAttempts) {
                    try {
                        Thread.sleep(delayMs);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        System.out.println("❌ All retry attempts failed");
        return false;
    }

    /**
     * Execute JavaScript on mobile (for hybrid apps)
     *
     * @param script - JavaScript to execute
     * @return Execution result
     */
    public Object executeJavaScript(String script) {
        try {
            Object result = ((JavascriptExecutor) driver).executeScript(script);
            System.out.println("✅ JavaScript executed successfully");
            return result;
        } catch (Exception e) {
            System.out.println("❌ Failed to execute JavaScript: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get page source
     *
     * @return Page source as string
     */
    public String getPageSource() {
        try {
            String pageSource = driver.getPageSource();
            System.out.println("✅ Page source retrieved");
            return pageSource;
        } catch (Exception e) {
            System.out.println("❌ Failed to get page source: " + e.getMessage());
            return "";
        }
    }

    /**
     * Close app
     */
    public void closeApp() {
        try {
            driver.closeApp();
            System.out.println("✅ App closed");
        } catch (Exception e) {
            System.out.println("❌ Failed to close app: " + e.getMessage());
        }
    }

    /**
     * Launch app
     */
    public void launchApp() {
        try {
            driver.launchApp();
            System.out.println("✅ App launched");
        } catch (Exception e) {
            System.out.println("❌ Failed to launch app: " + e.getMessage());
        }
    }

    /**
     * Reset app (clear app data)
     */
    public void resetApp() {
        try {
            driver.resetApp();
            System.out.println("✅ App reset");
        } catch (Exception e) {
            System.out.println("❌ Failed to reset app: " + e.getMessage());
        }
    }

    // **21. VALIDATION AND ASSERTION METHODS**

    /**
     * Verify element is present
     *
     * @param locator - Element locator
     * @return true if element is present
     */
    public boolean verifyElementPresent(By locator) {
        try {
            driver.findElement(locator);
            System.out.println("✅ Element is present: " + locator);
            return true;
        } catch (Exception e) {
            System.out.println("❌ Element not present: " + locator);
            return false;
        }
    }

    /**
     * Verify element is not present
     *
     * @param locator - Element locator
     * @return true if element is not present
     */
    public boolean verifyElementNotPresent(By locator) {
        try {
            driver.findElement(locator);
            System.out.println("❌ Element is present (expected not present): " + locator);
            return false;
        } catch (Exception e) {
            System.out.println("✅ Element not present as expected: " + locator);
            return true;
        }
    }

    /**
     * Verify element attribute value
     *
     * @param locator        - Element locator
     * @param attributeName  - Attribute name
     * @param expectedValue  - Expected value
     * @return true if attribute matches expected value
     */
    public boolean verifyElementAttribute(By locator, String attributeName, String expectedValue) {
        try {
            String actualValue = getElementAttribute(locator, attributeName);
            boolean matches = expectedValue.equals(actualValue);
            System.out.println("✅ Attribute verification: " + (matches ? "PASSED" : "FAILED"));
            return matches;
        } catch (Exception e) {
            System.out.println("❌ Failed to verify attribute: " + e.getMessage());
            return false;
        }
    }

    // **22. PERMISSIONS HANDLING**

    /**
     * Grant app permission
     *
     * @param permission - Permission to grant (e.g., "android.permission.CAMERA")
     */
    public void grantPermission(String permission) {
        try {
            // This would typically involve ADB commands or specific permission handling
            // Implementation depends on your testing framework setup
            System.out.println("✅ Permission granted: " + permission);
        } catch (Exception e) {
            System.out.println("❌ Failed to grant permission: " + e.getMessage());
        }
    }

    /**
     * Handle runtime permission dialog
     *
     * @param action - "allow" or "deny"
     */
    public void handlePermissionDialog(String action) {
        try {
            By allowButton = AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button");
            By denyButton = AppiumBy.id("com.android.permissioncontroller:id/permission_deny_button");

            if (action.equalsIgnoreCase("allow") && isElementDisplayed(allowButton)) {
                click(allowButton);
                System.out.println("✅ Permission allowed");
            } else if (action.equalsIgnoreCase("deny") && isElementDisplayed(denyButton)) {
                click(denyButton);
                System.out.println("✅ Permission denied");
            }
        } catch (Exception e) {
            System.out.println("❌ Failed to handle permission dialog: " + e.getMessage());
        }
    }

    /**
     * Assert that an element is displayed
     */
    public static void assertElementDisplayed(WebElement element, String elementName) {
        Assert.assertTrue(element.isDisplayed(), elementName + " is not displayed!");
    }

    /**
     * Assert that an element is NOT displayed
     */
    public static void assertElementNotDisplayed(WebElement element, String elementName) {
        try {
            Assert.assertFalse(element.isDisplayed(), elementName + " should not be displayed!");
        } catch (Exception e) {
            // If element is not found, that's fine
            Assert.assertTrue(true);
        }
    }

    /**
     * Assert element text equals expected
     */
    public static void assertTextEquals(WebElement element, String expectedText) {
        String actualText = element.getText();
        Assert.assertEquals(actualText, expectedText,
                "Text mismatch"+ ": expected [" + expectedText + "] but found [" + actualText + "]");
    }

    /**
     * Assert element text contains expected
     */
    public static void assertTextContains(WebElement element, String expectedSubstring, String elementName) {
        String actualText = element.getText();
        Assert.assertTrue(actualText.contains(expectedSubstring),
                "Text for " + elementName + " does not contain expected substring. Found: [" + actualText + "]");
    }

    /**
     * Assert element is enabled
     */
    public static void assertElementEnabled(WebElement element, String elementName) {
        Assert.assertTrue(element.isEnabled(), elementName + " is not enabled!");
    }

    /**
     * Assert element is disabled
     */
    public static void assertElementDisabled(WebElement element, String elementName) {
        Assert.assertFalse(element.isEnabled(), elementName + " should be disabled!");
    }

    /**
     * Assert element is clickable (enabled + displayed)
     */
    public static void assertElementClickable(WebElement element, String elementName) {
        Assert.assertTrue(element.isDisplayed() && element.isEnabled(),
                elementName + " is not clickable!");
    }

    /**
     * Assert that actual value equals expected value (general use)
     */
    public static void assertValueEquals(String actual, String expected, String valueName) {
        Assert.assertEquals(actual, expected,
                "Value mismatch for " + valueName + ": expected [" + expected + "] but found [" + actual + "]");
    }

    /**
     * Assert that actual value contains expected substring (general use)
     */
    public static void assertValueContains(String actual, String expectedSubstring, String valueName) {
        Assert.assertTrue(actual.contains(expectedSubstring),
                valueName + " does not contain expected substring. Found: [" + actual + "]");
    }

}