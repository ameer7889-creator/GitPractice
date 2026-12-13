package org.Automation;

import Files.POJO.LoginReq;
import Files.POJO.LoginResp;
import Files.POJO.OrderDetails;
import Files.POJO.Orders;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.Automation.ReUsableMethods.rawStrToJson;

public class ECommAPITest {
    @Test
    public void eComApi(){
        RequestSpecification reqSpec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").
                setContentType(ContentType.JSON).build();
        LoginReq loginReq = new LoginReq();
        loginReq.setUserEmail("ameer.4080@gmail.com");
        loginReq.setUserPassword("Password$123");

        //for bypassing SSL certification use "relaxedHTTPSValidation()" method

        //Login
        RequestSpecification reqLogin = given().log().all().spec(reqSpec).body(loginReq);
        LoginResp loginResp = reqLogin.when().post("/api/ecom/auth/login").then().log().all().
                extract().response().as(LoginResp.class);

        String token = loginResp.getToken();
        String userId = loginResp.getUserId();
        System.out.println("Token: " + token);
        System.out.println("UserId: " + userId);

        //Add product to the catalog
    RequestSpecification addProductToCatalog = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").
            addHeader("Authorization", token).build();

    RequestSpecification reqAddProduct = given().log().all().spec(addProductToCatalog).param("productName", "Catalog").
            param("productAddedBy", userId).param("productCategory","Documentary").
            param("productSubCategory", "docs").param("productPrice", 1234.00).
            param("productDescription", "Mydocs").param("productFor", "universal").
            multiPart("productImage", new File("/Users/AmeerShaik/Postman/app-preview.png"));

    String addProductResponse = reqAddProduct.when().post("/api/ecom/product/add-product").
            then().assertThat().statusCode(201).log().all().extract().response().asString();

//In Rest Assured, JsonPath is used to parse, navigate, and extract specific data from a JSON response body,
// allowing you to validate API responses or reuse extracted values (like tokens or IDs) in subsequent requests.

        JsonPath js = new JsonPath(addProductResponse);
        String productId = js.get("productId");
        System.out.println("Product ID: " + productId);

//Create order with above added product

        RequestSpecification createOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").
                addHeader("Authorization", token).setContentType(ContentType.JSON).build();

        OrderDetails orderDetails = new OrderDetails();
        orderDetails.setCountry("Iran");
        orderDetails.setProductOrderedId(productId);

        List<OrderDetails> ordersList = new ArrayList<>();
        ordersList.add(orderDetails);

        Orders orders = new Orders();
        orders.setOrders(ordersList);

        RequestSpecification createOrderReq = given().log().all().spec(createOrderBaseReq).body(orders);
        String createOrderResponse = createOrderReq.when().post("/api/ecom/order/create-order").then().assertThat().
                statusCode(201).log().all().extract().response().asString();
        JsonPath js1 = new JsonPath(createOrderResponse);
        String orderId = js1.getString("orders[0]");
        System.out.println("Order ID: " +orderId);

// Get the above order details
        RequestSpecification getOrderBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").
                addHeader("Authorization", token).setContentType(ContentType.JSON).build();

        String getOrderRes = given().log().all().spec(getOrderBase).queryParam("id",orderId).
                when().get("/api/ecom/order/get-orders-details").
                then().assertThat().statusCode(200).log().all().extract().response().asString();
        System.out.println(getOrderRes);

// Delete above created product from catalog

        RequestSpecification deleteProductBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").
                addHeader("Authorization", token).build();

        RequestSpecification deleteProdReq = given().log().all().spec(deleteProductBase).pathParam("productId", productId);
        String deleteProductResponse = deleteProdReq.when().delete("/api/ecom/product/delete-product/{productId}").
                then().assertThat().statusCode(200).extract().response().asString();

        JsonPath js2 = new JsonPath(deleteProductResponse);
        System.out.println((String) js2.get("message"));
        Assert.assertEquals(js2.get("message"), "Product Deleted Successfully");

//Delete above created order from account => orders

        RequestSpecification deleteOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/").
                addHeader("Authorization", token).setContentType(ContentType.JSON).build();

        RequestSpecification deleteOrderReq = given().log().all().spec(deleteOrderBaseReq).pathParam("OrderId", orderId);
        String deleteOrderResponse = deleteOrderReq.when().delete("/api/ecom/order/delete-order/{OrderId}").
                then().assertThat().statusCode(200).extract().response().asString();

        JsonPath deleteOrderMsg = rawStrToJson(deleteOrderResponse);
        System.out.println((String) deleteOrderMsg.get("message"));
        Assert.assertEquals(deleteOrderMsg.get("message"), "Orders Deleted Successfully");

    }

}
