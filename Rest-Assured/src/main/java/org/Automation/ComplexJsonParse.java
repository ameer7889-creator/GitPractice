package org.Automation;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;

public class ComplexJsonParse {
    public static void main(String[] args) {
        JsonPath js = new JsonPath(Payload.coursePrices());

        //1. Print No of courses returned by API
        int count = js.getInt("courses.size()");
        System.out.println("No of courses returned by API: " + count);
        //2.Print Purchase Amount
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println("Purchase amount: " + purchaseAmount);

        //3. Print Title of the first course
        System.out.println("First course title is: " + js.get("courses[0].title").toString());

        //4. Print All course titles and their respective Prices
        for(int i=0; i<count; i++){
            String title = js.get("courses["+i+"].title");
            int price = js.get("courses["+i+"].price");
            System.out.println("Course title: " + title + ", Price: " + price);
        }

        //5. Print no of copies sold by Playwright Course
        System.out.println("*****No.of copies sold by Playwright******");
        for(int i=0; i<count; i++){
            String courseTitle = js.get("courses["+i+"].title");
            if(courseTitle.equalsIgnoreCase("Playwright")){
                int copies = js.get("courses["+i+"].copies");
                System.out.println("Copies sold by Playwright is : " + copies);
                break;
            }
        }

        //6. Verify if Sum of all Course prices matches with Purchase Amount
        System.out.println("*****Verify if Sum of all Course prices matches with Purchase Amount******");
        int calculatedPurchaseAmount = 0;

        for(int i=0; i<count; i++){
            int price = js.getInt("courses["+i+"].price");
            int copies = js.getInt("courses["+i+"].copies");
            calculatedPurchaseAmount += price*copies;

        }
        System.out.println("Calculated total price is :" + calculatedPurchaseAmount);
        Assert.assertEquals(calculatedPurchaseAmount, purchaseAmount);







//        int calculatedPurchaseAmount = 0;
//        for (int i = 0; i < count; i++) {
//            String title = js.getString("courses[" + i + "].title");
//            int price = js.getInt("courses[" + i + "].price");
//            int copies = js.getInt("courses[" + i + "].copies");
//
//            System.out.println(title + " price:" + price + " copies:" + copies);
//
//            if ("Cypress".equals(title)) {
//                System.out.println("Cypress copies:" + copies);
//            }
//
//            calculatedPurchaseAmount += price * copies;
//        }
//
//        if (calculatedPurchaseAmount != purchaseAmount) {
//            throw new AssertionError(
//                    "Calculated purchase amount " + calculatedPurchaseAmount
//                            + " does not match dashboard purchase amount " + purchaseAmount
//            );
//        }
//
//        System.out.println("Calculated purchase amount:" + calculatedPurchaseAmount);
    }
}
