package org.Automation;

import io.restassured.path.json.JsonPath;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class OAuth2_Test {
    @Test
    public void OAuth2test() throws InterruptedException {
//        System.setProperty("webdriver.chrome.driver", "/Users/AmeerShaik/Downloads/Browser_drivers/chromedriver");
//        WebDriver driver = new ChromeDriver();
//
//        //Step 1: to get the auth code
//        driver.get("https://accounts.google.com/v3/signin/identifier?opparams=%253Fauth_url%253Dhttps%25253A%25252F%25252Faccounts.google.com%25252Fo%25252Foauth2%25252Fv2%25252Fauth&dsh=S84008511%3A1797141937029154&client_id=692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com&o2v=2&redirect_uri=https%3A%2F%2Frahulshettyacademy.com%2FgetCourse.php&response_type=code&scope=https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email&service=lso&flowName=GeneralOAuthFlow&continue=https%3A%2F%2Faccounts.google.com%2Fsignin%2Foauth%2Fv3%2Fconsent%3Fauthuser%3Dunknown%26part%3DAJi8hAMNYRZ4PNOTkG48tPhdhGSZMWxjue43UMvCnYHePdT47PpAfkEuUYHLTe9xA7iRVsQFg14utlpvQuFisotmJI63vTxfuaVlzAHdrnHsCWuOWB9CSmrW7XvOEc2ydcKW8WuRiMa-hRQHdmCywzACVswviJTRVi-UyfmqsnmJjvZKrd8fUquAojGAm2BnlGMdXQ1zmiKg3u0uZeg2jPg5gysH0JendfphlAH1cEFzmWA1OB0cTDwvb1Ba3rraF2dRMgXV8bJguiyLP105408VQxfYrPSdoNFqmkyWKfBqoTgH3YpsoaoBbuSRW2asf5T9erHTsFkHOAtHBVSc1TnwgSPr_AD-WoKFVT1fV7Zr9jlRhVQklf86qw24AGXGKf44Lx7bzUcsEMy9bQ_UEQyMb0s7YIPvzZ2zHTQl16xGeotQ60Ca3BMj7NBOx597buU-ILaDpDQAY_r1izd5BXI0AeqNTakFfg%26flowName%3DGeneralOAuthFlow%26as%3DS84008511%253A1797141937029154%26client_id%3D692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com%26requestPath%3D%252Fsignin%252Foauth%252Fv3%252Fconsent%23&app_domain=https%3A%2F%2Frahulshettyacademy.com&rart=ANgoxceA9c4bdy5avPN6fm91zdl8tB4wKMFZrVbq7APYVVfTSqR9U818qTcw2PiIXvYwT0c13fkwQqGkgZjAh2ouheeDd5_8_WlHZZ7iv2-f7_WXw-V52kY");
//        driver.findElement(By.cssSelector("input[aria-label='Email or phone']")).sendKeys("ameertestprod");
//        driver.findElement(By.cssSelector("input[aria-label='Email or phone']")).sendKeys(keys.ENTER);
//        Thread.sleep(3000);
//        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("");
//        driver.findElement(By.cssSelector("input[type='password']")).sendKeys(keys.ENTER);
//        Thread.sleep(3000);
//        String url = driver.getCurrentUrl();
        String url = "https://rahulshettyacademy.com/getCourse.php?iss=https://accounts.google.com&code=4/0AUn6Hd8BTTSiBda1BwMB04RFw9JpLp_U6MWI9jE0pl9i1oXGDDot9jrDsjvMKMl8vxmp3A&scope=email+https://www.googleapis.com/auth/userinfo.email+openid&authuser=0&prompt=none";
        String partialCode = url.split("code=")[1];
        String authCode = partialCode.split("&scope")[0];

        //Step 2: get the access token
        String accessTokenResponse = given().urlEncodingEnabled(false).
                queryParams("code", authCode).
                queryParams("client_Id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com").
                queryParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W").
                queryParams("redirect_uri", "https://rahulshettyacademy.com/getCourse.php").
                queryParams("grant_type", "authorization_code").
                when().log().all().post("https://www.googleapis.com/oauth2/v4/token").asString();

        JsonPath js = new JsonPath(accessTokenResponse);
        String accessToken = js.getString("access_token");

        //Step 3: hit the end point with access token
        String response = given().queryParam("access_token", accessToken).
                when(). log().all().get("https://rahulshettyacademy.com/getCourse.php").asString();

        System.out.println(response);
    }
}
