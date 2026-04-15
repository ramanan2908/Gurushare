package utilities;

import constants.TimeOuts;
import driver.DriverHandler;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class CommonUtils {

    Actions act;
    TakesScreenshot ts;
    public WebDriverWait wait;
    public WebDriver driver;



    private CommonUtils(){
    }

    private static WebDriverWait getWait(int timeout){
        return new WebDriverWait(DriverHandler.getDriver(), Duration.ofSeconds(timeout));
    }

    private static JavascriptExecutor js() {
        return (JavascriptExecutor) DriverHandler.getDriver();
    }

    public static WebElement wait_for_element_visibility(WebElement element){
        return getWait(TimeOuts.EXPLICIT_TIMEOUT).until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement wait_for_element_visibility_byLocator(By locator){
        return getWait(TimeOuts.EXPLICIT_TIMEOUT).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement wait_for_element_clickable_byLocator(By locator){
        return getWait(TimeOuts.EXPLICIT_TIMEOUT).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement wait_for_element_clickable(WebElement element){
        return getWait(TimeOuts.EXPLICIT_TIMEOUT).until(ExpectedConditions.elementToBeClickable(element));
    }

    public static boolean wait_for_title_has(String title){
        return getWait(TimeOuts.EXPLICIT_TIMEOUT).until(ExpectedConditions.titleContains(title));
    }

    public static void wait_for_pagetoLoad() {
        getWait(TimeOuts.EXPLICIT_TIMEOUT).until((WebDriver driver) -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
    }

    public static void jsClick(WebElement element) {
        js().executeScript("arguments[0].click();", element);
    }

    public static void scrollIntoView(WebElement element) {
        js().executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center', inline: 'center'});", element);
    }

    public static void scrollToBottom() {
        js().executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public static void setValueUsingJS(WebElement element, String value) {
        js().executeScript("arguments[0].value=arguments[1];", element, value);
    }

    public static String getTitleUsingJS() {
        return js().executeScript("return document.title").toString();
    }

    public static void click_element(WebElement element) {
        wait_for_element_clickable(element).click();
    }

    public static void click_element_by_locator(By locator) {
        wait_for_element_clickable_byLocator(locator).click();
    }

    public static void type_value(WebElement element, String keys){
        wait_for_element_visibility(element);
    }

    public static void type_Values(By locator, String keys){
        WebElement element = wait_for_element_visibility_byLocator(locator);
        element.clear();
        element.sendKeys(keys);
    }

    public static void type_Values(WebElement element, String keys){
        wait_for_element_visibility(element);
        element.clear();
        element.sendKeys(keys);
    }







    public void click_Element(WebElement element){

        WebElement elementClick = wait.until(ExpectedConditions.elementToBeClickable(element));
        elementClick.click();
    }
    public void type_Values(String data, WebElement element){
        WebElement valueField = wait.until(ExpectedConditions.visibilityOf(element));
        valueField.sendKeys(data);
    }
    public void move_mouse_to_Element(WebElement element){
        WebElement mouseHover = wait.until(ExpectedConditions.visibilityOf(element));
        act = new Actions(driver);
        act.moveToElement(element).perform();
    }
    public void drag_and_drop(WebElement element1, WebElement element2){
        WebElement source = wait.until(ExpectedConditions.visibilityOf(element1));
        WebElement target = wait.until(ExpectedConditions.visibilityOf(element2));
        act = new Actions(driver);
        act.dragAndDrop(source,target).perform();
    }
    public void scroll_to_element(WebElement element){
        WebElement scroll = wait.until(ExpectedConditions.visibilityOf(element));
        act = new Actions(driver);
        act.scrollToElement(scroll).perform();
    }
    public void type_value_and_enter(WebElement element, String text){
        WebElement inputField = wait.until(ExpectedConditions.visibilityOf(element));
        act = new Actions(driver);
        act.sendKeys(inputField,text, Keys.ENTER).build().perform();
    }
    public void take_screenshot(String filename){
        ts = (TakesScreenshot) driver;
        try {
            File src = ts.getScreenshotAs(OutputType.FILE);
            File des = new File("target/Oranges/"+filename+".png");
            FileUtils.copyFile(src, des);
            System.out.println("Screenshot Taken");
        } catch (IOException e) {
            System.out.println("File path is wrong");
        }
    }
    public void setImplicityTime(long sec){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
    }
    public void upload(WebElement element, String fileName) throws InterruptedException, AWTException {
        String filepath = "C:\\Users\\raman\\Downloads\\"+fileName;
        StringSelection select = new StringSelection(filepath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(select, null);
        Robot rob =new Robot();
        element.click();
        Thread.sleep(2000);
        rob.keyPress(KeyEvent.VK_CONTROL);
        rob.keyPress(KeyEvent.VK_V);
        rob.keyRelease(KeyEvent.VK_V);
        rob.keyRelease(KeyEvent.VK_CONTROL);
        Thread.sleep(2000);
        rob.keyPress(KeyEvent.VK_ENTER);
        rob.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(2000);
    }





}
