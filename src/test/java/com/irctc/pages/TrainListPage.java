package com.irctc.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class TrainListPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    By searchHeading = By.xpath("//*[@id='divMain']/div/app-train-list/div[4]/div[2]/div[3]/div[1]/span");
    By trainNames    = By.xpath("//*[@id='divMain']/div/app-train-list/div[4]/div[2]/div[3]/div[5]/div/div[1]/app-train-avl-enq/div[1]/div[1]/div[1]/strong");

    public TrainListPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js     = (JavascriptExecutor) driver;
    }

    // Verify search results heading contains correct cities and date
    public void verifySearchResults(String fromCity, String toCity, String date) {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(searchHeading));
        String headingText = heading.getText();
        System.out.println("Search heading: " + headingText);

        if (headingText.contains(fromCity) && headingText.contains(toCity) && headingText.contains(date)) {
            System.out.println("Verification Passed - Correct cities and date shown");
        } else {
            System.out.println("Verification Failed - Heading does not match search criteria");
        }
    }

    // Scroll to bottom to load all trains then display count and names
    public void displayTrainDetails() {
        // Scroll to bottom of page to load all trains
        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");
        while (true) {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            try { Thread.sleep(3000); } catch (Exception e) {}
            long newHeight = (long) js.executeScript("return document.body.scrollHeight");
            if (newHeight == lastHeight) break;
            lastHeight = newHeight;
        }

        // Scroll back to top
        js.executeScript("window.scrollTo(0, 0);");
        try { Thread.sleep(1000); } catch (Exception e) {}

        // Get all train names
        List<WebElement> trains = driver.findElements(trainNames);
        System.out.println("─────────────────────────────────────");
        System.out.println("Total trains available: " + trains.size());
        System.out.println("─────────────────────────────────────");
        for (int i = 0; i < trains.size(); i++) {
            System.out.println((i + 1) + ". " + trains.get(i).getText());
        }
        System.out.println("─────────────────────────────────────");
    }

     // Take fullscreen screenshot using JS scroll and capture
    public void takeScreenshot() {
        try {
            // Maximize window before screenshot
            driver.manage().window().maximize();
            try { Thread.sleep(500); } catch (Exception e) {}

            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File("train_results_screenshot.png");
            FileHandler.copy(screenshot, destination);
            System.out.println("Screenshot saved: " + destination.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }

    // Close the browser
    public void closeApplication() {
        System.out.println("Test completed - browser remains open");
    }
}