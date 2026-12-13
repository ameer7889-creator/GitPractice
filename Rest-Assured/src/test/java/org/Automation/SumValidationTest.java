package org.Automation;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SumValidationTest {
    @Test
    public void sumOfCourses() {
        JsonPath js = new JsonPath(Payload.coursePrices());
        int count = js.getInt("courses.size()");
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        int calculatedTotalPrice = 0;
        for (int i = 0; i < count; i++) {
            int price = js.getInt("courses[" + i + "].price");
            int copies = js.getInt("courses[" + i + "].copies");
            calculatedTotalPrice += price * copies;
        }

        Assert.assertEquals(calculatedTotalPrice, purchaseAmount);
    }
}
