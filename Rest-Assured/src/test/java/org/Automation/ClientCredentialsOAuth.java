package org.Automation;

import Files.POJO.Api;
import Files.POJO.GetCources;
import Files.POJO.WebAutomation;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;


public class ClientCredentialsOAuth {
    @Test
    public void authServer() {
        String clientID = System.getenv("OAUTH_CLIENT_ID");
        String clientSecret = System.getenv("OAUTH_CLIENT_SECRET");
        if (clientID == null || clientID.trim().isEmpty()
                || clientSecret == null || clientSecret.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Set OAUTH_CLIENT_ID and OAUTH_CLIENT_SECRET before running this test.");
        }

        String[] courseTitles = {"Selenium", "Playwright", "api"};
        Response tokenResponse = given()
                .formParam("client_id", clientID)
                .formParam("client_secret", clientSecret)
                .formParam("grant_type", "client_credentials")
                .formParam("scope", "trust")
                .when()
                .post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceowner/token");

        Assert.assertEquals(tokenResponse.statusCode(), 200, "Token request failed.");

        JsonPath js = new JsonPath(tokenResponse.asString());
        String accessToken = js.getString("access_token");
        Assert.assertNotNull(accessToken, "Token response did not contain an access token.");
        Assert.assertFalse(accessToken.trim().isEmpty(),
                "Token response contained an empty access token.");

        Response coursesResponse = given()
                .queryParams("access_token", accessToken)
                .when()
                .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails");
        Assert.assertEquals(coursesResponse.statusCode(), 200, "Course request failed.");

        GetCources gc = coursesResponse.as(GetCources.class);
        Assert.assertNotNull(gc.getCourses(), "Course response did not contain courses.");
        List<Api> apiCourses = gc.getCourses().getApi();

        for (Api apiCourse : apiCourses) {
            if ("Soap UI".equalsIgnoreCase(apiCourse.getCourseTitle())) {
                System.out.println(apiCourse.getPrice());
                break;
            }
        }
        ArrayList<String> a = new ArrayList<>();
        List<WebAutomation> wA = gc.getCourses().getWebAutomation();
        Assert.assertNotNull(wA, "Course response did not contain web automation courses.");

        for (WebAutomation course : wA) {
            a.add(course.getCourseTitle());
        }
        List<String> expectedCources = Arrays.asList(courseTitles);
        Assert.assertEquals(a, expectedCources);
    }
}
