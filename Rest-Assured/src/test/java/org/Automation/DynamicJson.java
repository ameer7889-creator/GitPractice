package org.Automation;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class DynamicJson {
    @Test(dataProvider = "BooksData")
    public void addBook(String isbn, String aisle) {
        RestAssured.baseURI = "http://216.10.245.166";
        String response = given()
                .header("Content-Type", "application/json")
                .body(Payload.addBook(isbn, aisle))
                .when()
                .post("/Library/Addbook.php")
                .then()
                .assertThat()
                .statusCode(200)
                .extract()
                .response()
                .asString();
        JsonPath js = ReUsableMethods.rawStrToJson(response);
        String bookID = js.getString("ID");
        Assert.assertEquals(bookID,isbn+aisle);
        System.out.println(bookID);

        //delete book

        String delResponse = given().
                header("Content-Type", "application/json").
                body(bookID).when().delete("/Library/DeleteBook.php").
                then().assertThat().statusCode(200).extract().asString();
        System.out.println(delResponse);

    }

    @DataProvider(name="BooksData")
    public Object[][] getData(){
        //Array = Collection of elements
        //Multi Dimensional Array = Collection of Arrays
        return new Object[][] {{"abed", "2312"},{"UDSe","60996"},{"MNFG", "3453"}};
    }
}
