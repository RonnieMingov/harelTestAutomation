package Tests;

import Pages.TravelPage;
import Utilities.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TravelInsuranceTest extends BaseTest {

    @Test
    public void testTravelPurchaseFlow() {
        TravelPage travelPage = new TravelPage(driver);

        BaseTest.openSite();
        System.out.println("דף ביטוח נסיעות נפתח");

        travelPage.clickFirstPurchase();
        System.out.println("רכישת ביטוח נסיעות בפעם הראשונה");

        travelPage.chooseContinent();
        System.out.println("היבשת הנבחרת");

        travelPage.clickNextToDates();
        System.out.println("מעבר לדף בחירת תקופת הביטוח");

        travelPage.selectDates();


        Assert.assertTrue(travelPage.verifyTotalDays(), "סך הכל ימים  תקין!");

        travelPage.clickNextToTravelers();

        Assert.assertTrue(travelPage.verifyTravelersPageOpened(), "דף פרטי הנוסעים נפתח!");
    }
}
