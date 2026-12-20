package com.test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.Assert;

public class SeleniumTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");
    }

    // 1 Text Testing
    @Test
    public void textTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement input = driver.findElement(By.tagName("input"));
        input.sendKeys("12345");
        Assert.assertEquals(input.getAttribute("value"), "12345");
        System.out.println("Text Test Passed");
        Thread.sleep(2500);
    }

    // 2 Button Testing
    @Test
    public void buttonTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        WebElement button = driver.findElement(
            By.xpath("//button[text()='Add Element']")
        );
        Assert.assertTrue(button.isDisplayed());
        System.out.println("Button Test Passed");
        
        Thread.sleep(2500);    }

    // 3 Checkbox Testing
    @Test
    public void checkboxTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        WebElement checkbox = driver.findElement(
            By.xpath("(//input[@type='checkbox'])[1]")
        );

        checkbox.click();
        Assert.assertTrue(checkbox.isSelected());
        System.out.println("Checkbox Test Passed");
        Thread.sleep(2500);
    }

    // 4 Click Testing
    @Test
    public void clickTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        driver.findElement(
            By.xpath("//button[text()='Add Element']")
        ).click();

        WebElement deleteButton = driver.findElement(
            By.xpath("//button[text()='Delete']")
        );

        Assert.assertTrue(deleteButton.isDisplayed());
        System.out.println("Click Test Passed");
        Thread.sleep(2500);
    }

    // 5 Keyboard Keys Testing
    @Test
    public void keysTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/key_presses");
        WebElement input = driver.findElement(By.id("target"));
        input.sendKeys(Keys.SHIFT + "a");
        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result, "You entered: A");
        System.out.println("Keys Test Passed");
        Thread.sleep(2500);
    }

    // 6 Navigation Testing
    @Test
    public void navigationTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/");
        driver.navigate().to(
            "https://the-internet.herokuapp.com/checkboxes"
        );
        Assert.assertTrue(driver.getCurrentUrl().contains("checkboxes"));
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
        System.out.println("Navigation Test Passed");
        Thread.sleep(2500);
    }

    // 7 Manage Testing
    @Test
    public void manageTest() {
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(
            java.time.Duration.ofSeconds(10)
        );

        Assert.assertTrue(driver.manage().window().getSize().getWidth() > 0);
        System.out.println("Manage Test Passed");
    }

    // 8 Windows Testing
    @Test
    public void windowsTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/windows");
        String parent = driver.getWindowHandle();
        driver.findElement(By.linkText("Click Here")).click();
        // Switch to new window
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parent)) {
                driver.switchTo().window(window);
               
            }
            Thread.sleep(2500);
        }

        Assert.assertEquals(
            driver.findElement(By.tagName("h3")).getText(),
            "New Window"
        );

        System.out.println("New Window Opened");
        // Switch back to parent window
        driver.switchTo().window(parent);
        System.out.println("Switched to Parent Window");
        Thread.sleep(2500);
    }

    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser Closed");
        }
    }
}