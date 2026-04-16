package com.irctc.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    By fromField       = By.xpath("/html/body/app-root/app-home/div[2]/div/app-main-page/div/div/div[1]/div[1]/div/app-jp-input/div/form/div[2]/div[1]/div/p-autocomplete/span/input");
    By toField         = By.xpath("/html/body/app-root/app-home/div[2]/div/app-main-page/div/div/div[1]/div[1]/div/app-jp-input/div/form/div[2]/div[2]/div/p-autocomplete/span/input");
    By fromSuggestions = By.xpath("//*[@id='pr_id_1_list']/li");
    By toSuggestions   = By.xpath("//*[@id='pr_id_2_list']/li");
    By dateField       = By.xpath("//*[@id='jDate']/span/input");
    By classDropdown   = By.xpath("//*[@id='journeyClass']/div");
    By sleeperClass    = By.xpath("//*[@id='journeyClass']/div/div[4]/div/ul/p-dropdownitem[12]/li/span");
    By disabilityChk   = By.xpath("//*[@id='divMain']/div/app-main-page/div/div/div[1]/div[1]/div/app-jp-input/div/form/div[5]/div/span[1]/label");
    By confirmPopup    = By.xpath("/html/body/app-root/app-home/div[2]/div/app-main-page/div/div/div[1]/div[1]/div/app-jp-input/p-confirmdialog/div/div/div[3]/button/span[2]");
    By findTrainsBtn   = By.xpath("//*[@id='divMain']/div/app-main-page/div/div/div[1]/div[1]/div/app-jp-input/div/form/div[6]/div/button");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Step 1 - Open IRCTC website
    public void openWebsite() {
        driver.get("https://www.irctc.co.in");
        wait.until(ExpectedConditions.titleContains("IRCTC"));
    }

    // Step 1 - Get page title
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Step 2 - Accept alert if present
    public void acceptAlertIfPresent() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            System.out.println("Alert accepted");
        } catch (Exception e) {
            System.out.println("No alert found, continuing...");
        }
    }

    // Handle confirmation popup if present
    public void acceptConfirmPopupIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.elementToBeClickable(confirmPopup)).click();
            System.out.println("Confirmation popup accepted");
        } catch (Exception e) {
            System.out.println("No confirmation popup, continuing...");
        }
    }

    // Step 3 - Type in From field and select station
    public void selectFromStation(String searchText, String stationName) {
        WebElement from = wait.until(ExpectedConditions.elementToBeClickable(fromField));
        from.click();
        from.clear();
        from.sendKeys(searchText);

        wait.until(ExpectedConditions.visibilityOfElementLocated(fromSuggestions));
        List<WebElement> options = driver.findElements(fromSuggestions);
        for (WebElement option : options) {
            if (option.getText().contains(stationName)) {
                option.click();
                break;
            }
        }
    }

    // Step 4 - Type in To field and select station
    public void selectToStation(String searchText, String stationName) {
        WebElement to = wait.until(ExpectedConditions.elementToBeClickable(toField));
        to.click();
        to.clear();
        to.sendKeys(searchText);

        wait.until(ExpectedConditions.visibilityOfElementLocated(toSuggestions));
        List<WebElement> options = driver.findElements(toSuggestions);
        for (WebElement option : options) {
            if (option.getText().contains(stationName)) {
                option.click();
                break;
            }
        }
    }

    // Step 5 - Select journey date (days from today read from Excel)
    public void selectJourneyDate(int daysFromToday) {
        java.time.LocalDate futureDate = java.time.LocalDate.now().plusDays(daysFromToday);
        int targetDay  = futureDate.getDayOfMonth();
        int targetYear = futureDate.getYear();
        String monthName = futureDate.getMonth().getDisplayName(
                java.time.format.TextStyle.FULL, java.util.Locale.ENGLISH);

        // Click date field to open calendar
        wait.until(ExpectedConditions.elementToBeClickable(dateField)).click();
        try { Thread.sleep(1000); } catch (Exception e) {}

        // Navigate to correct month if needed
        for (int i = 0; i < 2; i++) {
            WebElement header = driver.findElement(
                    By.xpath("//*[@id='jDate']/span/div/div/div[1]/div"));
            String headerText = header.getText();
            if (headerText.contains(monthName) && headerText.contains(String.valueOf(targetYear))) {
                break;
            }
            driver.findElement(By.xpath("//*[@id='jDate']/span/div/div/div[1]/a[2]/span")).click();
            try { Thread.sleep(500); } catch (Exception e) {}
        }

        // Find only enabled date cells and click matching day
        List<WebElement> dayCells = driver.findElements(
                By.xpath("//*[@id='jDate']/span/div/div/div[2]/table/tbody/tr/td[not(contains(@class,'p-datepicker-other-month')) and not(contains(@class,'p-disabled'))]/a"));

        for (WebElement cell : dayCells) {
            if (cell.getText().trim().equals(String.valueOf(targetDay))) {
                cell.click();
                System.out.println("Date selected: " + futureDate);
                break;
            }
        }
    }

    // Step 6 - Select Sleeper class from dropdown
    public void selectSleeperClass() {
        wait.until(ExpectedConditions.elementToBeClickable(classDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(sleeperClass)).click();
        System.out.println("Sleeper class selected");
    }

    // Step 7 - Check Person With Disability checkbox
    public void selectDisabilityConcession() {
        wait.until(ExpectedConditions.elementToBeClickable(disabilityChk)).click();
        System.out.println("Disability concession checkbox selected");
    }

    // Step 8 - Click Find Trains button
    public void clickFindTrains() {
        wait.until(ExpectedConditions.elementToBeClickable(findTrainsBtn)).click();
        System.out.println("Find Trains button clicked");
    }
}