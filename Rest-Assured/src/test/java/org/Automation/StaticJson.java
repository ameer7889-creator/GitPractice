package org.Automation;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;

public class StaticJson {
    @Test
    public void addStaticBook() throws IOException {
        // Rest Assured works on 3 principles. Given, When, Then
        // given - all input details,
        // when - submit the API, resource and http method
        // then - validate the response
        // log().all() - prints all the details of the request and response

        //convert Content of the Json file to String -> content of file to covert to byte --> Byte data to String
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String response = given().log().all().queryParam("key", "qaclick123").
                header("Content-Type", "application/json").
                body(new String(Files.readAllBytes(Paths.get("/Users/AmeerShaik/Downloads/API Testing/AddPlace.json")))).
                when().post("/maps/api/place/add/json").
                then().assertThat().statusCode(200).body("scope", equalTo("APP")).
                header("server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
        System.out.println(response);

        JsonPath js = new JsonPath(response);//for parsing Json
        String placeId = js.getString("place_id");
        System.out.println("Placed ID: " + placeId);

        //Update Place
        String newAddress = "Summer updated Walk, Canada";
        given().queryParam("key", "qaclick123").header("Content-Type", "application/json")
                .body("{\n" +
                        "\"place_id\":\"" + placeId + "\",\n" +
                        "\"address\":\"" + newAddress + "\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}").
                when().put("/maps/api/place/update/json").
                then().log().all().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated"));

        //Get the updated place to validate the new address

        String getPLaceResponse = given().queryParam("key", "qaclick123").queryParam("place_id", placeId).
                when().get("/maps/api/place/get/json").
                then().log().all().assertThat().statusCode(200).extract().response().asString();
        JsonPath js1 = ReUsableMethods.rawStrToJson(getPLaceResponse); //reusable method to convert raw string to json
        String actualAddress = js1.getString("address");
        System.out.println("Actual Address: " + actualAddress);
        Assert.assertEquals(actualAddress, newAddress);
    }
}
