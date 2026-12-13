package org.Automation;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class AppTest {
    @Test
    public void parsesJsonUsingGPath() {
        String scope = JsonPath.from("{\"scope\":\"APP\"}").getString("scope");

        assertEquals(scope, "APP");
    }

    @Test
    public void extractsOrderIdFromOrdersArray() {
        String orderId = JsonPath.from("{\"orders\":[\"order-123\"]}").getString("orders[0]");

        assertEquals(orderId, "order-123");
    }

    @Test
    public void calculatesComplexJsonPurchaseAmount() {
        JsonPath js = new JsonPath(Payload.coursePrices());
        int count = js.getInt("courses.size()");
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        int calculatedPurchaseAmount = 0;

        for (int i = 0; i < count; i++) {
            calculatedPurchaseAmount += js.getInt("courses[" + i + "].price")
                    * js.getInt("courses[" + i + "].copies");
        }

        assertEquals(count, 5);
        assertEquals(js.getString("courses[1].title"), "Cypress");
        assertEquals(js.getInt("courses[1].copies"), 4);
        assertEquals(calculatedPurchaseAmount, purchaseAmount);
    }
}
