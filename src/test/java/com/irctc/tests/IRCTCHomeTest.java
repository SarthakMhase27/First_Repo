package com.irctc.tests;

import com.irctc.base.BaseTest;
import com.irctc.pages.HomePage;
import com.irctc.pages.TrainListPage;
import com.irctc.utils.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IRCTCHomeTest extends BaseTest {

    // Path to Excel file
    String excelPath = System.getProperty("user.dir") + "/src/test/resources/testdata/TestData.xlsx";

    @Test
    public void testIRCTCFlow() {

        // Read test data from Excel
        ExcelReader excel = new ExcelReader(excelPath, "IRCTCData");
        String fromSearch      = excel.getCellValue(1, 0);
        String fromStation     = excel.getCellValue(1, 1);
        String toSearch        = excel.getCellValue(1, 2);
        String toStation       = excel.getCellValue(1, 3);
        int daysFromToday      = (int) Double.parseDouble(excel.getCellValue(1, 4));
        excel.close();

        System.out.println("Test data loaded from Excel");
        System.out.println("From: " + fromStation + " | To: " + toStation + " | Days: " + daysFromToday);

        HomePage homePage = new HomePage(driver);

        // Step 1 - Open website and verify title
        homePage.openWebsite();
        String title = homePage.getPageTitle();
        Assert.assertTrue(title.contains("IRCTC"));
        System.out.println("Step 1 Passed - Correct page opened");

        // Step 2 - Accept alert if present
        homePage.acceptAlertIfPresent();
        System.out.println("Step 2 Passed - Alert handled");

        // Step 3 - Select From station
        homePage.selectFromStation(fromSearch, fromStation);
        System.out.println("Step 3 Passed - From station selected");

        // Step 4 - Select To station
        homePage.selectToStation(toSearch, toStation);
        System.out.println("Step 4 Passed - To station selected");

        // Step 5 - Select journey date
        homePage.selectJourneyDate(daysFromToday);
        System.out.println("Step 5 Passed - Journey date selected");

        // Step 6 - Select Sleeper class
        homePage.selectSleeperClass();
        System.out.println("Step 6 Passed - Sleeper class selected");

        // Step 7 - Select disability concession checkbox
        homePage.selectDisabilityConcession();
        System.out.println("Step 7 Passed - Disability concession selected");

        // Accept confirmation popup
        homePage.acceptConfirmPopupIfPresent();

        // Step 8 - Click Find Trains button
        homePage.clickFindTrains();
        System.out.println("Step 8 Passed - Find Trains button clicked");

        // ── Train List Page ─────────────────────────────────────────────
        TrainListPage trainListPage = new TrainListPage(driver);

        // Step 9 - Verify search results
        trainListPage.verifySearchResults("HYDERABAD", "PUNE", "Apr");
        System.out.println("Step 9 Passed - Search results verified");

        // Step 10 - Display train details
        trainListPage.displayTrainDetails();
        System.out.println("Step 10 Passed - Train details displayed");

        // Step 11 - Take screenshot
        trainListPage.takeScreenshot();
        System.out.println("Step 11 Passed - Screenshot captured");

        // Step 12 - Close application
        trainListPage.closeApplication();
        System.out.println("Step 12 Passed - Application closed");
    }
}