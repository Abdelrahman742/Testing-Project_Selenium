package My_Framework;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.By;
import java.util.NoSuchElementException;
import java.util.Set;

public class seleniumFramework 
{
    private WebDriver browser;
    private WebDriverWait wait;
    
    
    public void initializeBrowser(){
        browser = new ChromeDriver();
        browser.manage().window().maximize();
        wait = new WebDriverWait(browser, Duration.ofSeconds(30));
        System.out.println("browser is opened and maximize");
    }
    public void implicitWait(int seconds){
        browser.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        System.out.println("Implicit wait is done it is "+ seconds+" seconds");
    }
    public void explicitWait(By locator, int timeoutSeconds){
        new WebDriverWait(browser, Duration.ofSeconds(timeoutSeconds)).until(ExpectedConditions.presenceOfElementLocated(locator));
        System.out.println("explicit wait is done it is "+ timeoutSeconds+" seconds , and locator is "+locator);
    }
    public void fluentWait(By locator, int timeoutSeconds, int pollingMillis, String timeoutMessage){
        new FluentWait<>(browser).withTimeout(Duration.ofSeconds(timeoutSeconds))
                .withMessage(timeoutMessage)
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
        System.out.println("FluentWait is done");
    }
    public void navigateToURL(String url){
        browser.get(url);
        System.out.println("the current url is "+url);
    }
    public String getPageTitle(){
        System.out.println("Title is "+browser.getTitle());
        return browser.getTitle();
    }
    public String getCurrentURL(){
        System.out.println("Url is "+browser.getCurrentUrl());
        return browser.getCurrentUrl();
    }
    public void click(By locator){
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
        System.out.println("element with locator "+locator+" is clicked");
    }
    public void rightClick(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Actions(browser).contextClick(element).perform();
        System.out.println("Right-clicked on element: " + locator);
    }
    public void sendKeys_action(By locator,String text,By locator2,String text2){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        //WebElement element2 = wait.until(ExpectedConditions.visibilityOfElementLocated(locator2));
        Actions action = new Actions(browser);
        action.click(element).sendKeys(text,Keys.TAB).sendKeys(text2).perform();
        System.out.println("sendKeys using actions is done");
    }
    public void sendKeys(By locator, String text){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Actions action = new Actions(browser);
        action.click(element).sendKeys(text,Keys.TAB).perform();
        System.out.println("Send keys for element: " + locator);
    }
    public String getText(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        String textOfElement = element.getText();
        System.out.println("element "+locator+" has text "+textOfElement);
        return textOfElement;
    }
    public void selectDropdownByVisibleText(By locator, String visibleText){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select DropDownMenu = new Select(element);
        DropDownMenu.selectByVisibleText(visibleText);
        System.out.println("Selected dropdown value by visible text: " + visibleText);
    }
    public void selectDropdownByIndex(By locator, int index){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select DropDownMenu = new Select(element);
        DropDownMenu.selectByIndex(index);
        System.out.println("Selected dropdown value by index: " + index);
    }
    public void selectDropdownByValue(By locator, String value) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select select = new Select(dropdown);
        select.selectByValue(value);
        System.out.println("Edges: Selected dropdown value by value: " + value);
    }
    public void dragAndDrop(By sourceLocator, By targetLocator){
      WebElement source = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceLocator));
      WebElement target = wait.until(ExpectedConditions.visibilityOfElementLocated(targetLocator));
      new Actions(browser).dragAndDrop(source, target).perform();
      System.out.println("Dragged element " + sourceLocator + " and dropped on " + targetLocator);  
    }
    public void checkCheckbox(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        if (!element.isSelected())
        {
            new Actions(browser).click(element).sendKeys(Keys.TAB).perform();
            System.out.println("Checked the checkbox " + locator);
        } 
        else 
        {
            System.out.println("Checkbox already checked " + locator);
        }
    }
    public void uncheckCheckbox(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        if(element.isSelected())
        {
            new Actions(browser).click(element).sendKeys(Keys.TAB).perform();
            System.out.println("unchecked the checkbox " + locator);
        }
        else
        {
            System.out.println("Checkbox already unchecked " + locator);
        }
    }
    public void selectRadioButton(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        if (!element.isSelected())
        {
            new Actions(browser).click(element).sendKeys(Keys.TAB).perform();
            System.out.println("Checked the radioButton " + locator);
        } 
        else 
        {
            System.out.println("radioButton already checked " + locator);
        }
    }
    public void unselectRadioButton(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        if(element.isSelected())
        {
            new Actions(browser).click(element).sendKeys(Keys.TAB).perform();
            System.out.println("unchecked the radioButton " + locator);
        }
        else
        {
            System.out.println("radioButton already unchecked " + locator);
        }
    }
    public void switchToWindowByTitle(String windowTitle){
        String currentWindow = browser.getWindowHandle();
        Set<String> allWindows = browser.getWindowHandles();
        for (String window : allWindows) {
            browser.switchTo().window(window);
            if (browser.getTitle().equals(windowTitle)) {
                System.out.println("Switched to window with title: " + windowTitle);
                return;
            }
        }
        browser.switchTo().window(currentWindow);
        System.out.println("Window with title '" + windowTitle + "' not found. Stayed in original window.");
    }
    public void switchToWindowByHandle(String windowHandle){
        Set<String> allWindows = browser.getWindowHandles();
        if (allWindows.contains(windowHandle)) {
            browser.switchTo().window(windowHandle);
            System.out.println("Switched to window handle: " + windowHandle);
        } 
        else {
            System.out.println("Window handle " + windowHandle + " does not exist. No switch performed.");
        }
    }
    public void closeCurrentWindow() {
        browser.close();
        System.out.println("Closed current window.");
    }
    public void navigateBack() {
        browser.navigate().back();
        System.out.println("Navigated back.");
    }
    public void navigateForward() {
        browser.navigate().forward();
        System.out.println("Navigated forward.");
    }
    public void refreshPage() {
        browser.navigate().refresh();
        System.out.println("Page refreshed.");
    }
    public void scrollToElement(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Actions(browser).scrollToElement(element).perform();
        System.out.println("Scrolled to "+locator);
    }
    public void acceptAlert(){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        System.out.println("switch to alert accept is done");
    }
    public void dismissAlert(){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
        System.out.println("switch to alert dismiss is done");
    }
    public String getAlertText(){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertText = alert.getText();
        System.out.println("alert text is "+alertText);
        return alertText;
    }
    public void sendTextToAlert(String text){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
        System.out.println("send text in alert then switch to alert accept is done");
    }
    public void closeBrowser() {
        if (browser != null) {
            browser.quit();
            System.out.println("Browser Closed.");
        }
    }
    
    public void moveToElement(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Actions(browser).moveToElement(element).perform();
        System.out.println("Moved to element "+locator);
    }
    public void ArrowUp(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.sendKeys(Keys.ARROW_UP);
        System.out.println("Increased by 1");
    }
    
}
