package org.Automation;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SumValidations {
    @Test
    public void sumOfCourses(){
        int totalAmount =0;
        JsonPath js = new JsonPath(Payload.coursePrices());
        int count = js.getInt("courses.size()");
        for(int i=0; i<count; i++){
            int price = js.getInt("courses["+i+"].price");
            int copies = js.getInt("courses["+i+"].copies");
            totalAmount += price*copies;
        }
        System.out.println("total price is :" + totalAmount);
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        Assert.assertEquals(totalAmount, purchaseAmount);
    }

}
