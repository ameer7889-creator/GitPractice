package org.Automation;

import Files.POJO.AddPlace;
import Files.POJO.Location;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class SpecBuilderTest {
    @Test
    public void serializeTest(){
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        AddPlace ap = new AddPlace();
        ap.setWebsite("https://rahulshettyacademy.com");
        ap.setAccuracy(50);
        ap.setAddress("29, side layout, cohen 09");
        ap.setLanguage("French-IN");
        ap.setName("Frontline house");
        ap.setPhone_number("(+91) 983 893 3937");
        List<String> mylist = new ArrayList<String>();
        mylist.add("shoe park");
        mylist.add("shop");
        ap.setTypes(mylist);
        Location l = new Location();
        l.setLat(-38.383494);
        l.setLng(33.427362);
        ap.setLocation(l);
    // Request spec builder
        RequestSpecification reqSpec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").
                addQueryParam("key", "qaclick123").
                setContentType(ContentType.JSON).build();

    // Response spec builder
        ResponseSpecification resSpec = new ResponseSpecBuilder().expectStatusCode(200).
                expectContentType(ContentType.JSON).build();
    // given() - what all attaching to request
    // when() - what all giving to request
    // then() - what we attached is getting back

        RequestSpecification res =  given().spec(reqSpec).body(ap);
        Response response = res.when().post("/maps/api/place/add/json").
                then().spec(resSpec).extract().response();

        String responseString = response.asString();
        System.out.println(responseString);

    }
}
