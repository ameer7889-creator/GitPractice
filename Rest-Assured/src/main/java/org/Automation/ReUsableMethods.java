package org.Automation;

import io.restassured.path.json.JsonPath;

public class ReUsableMethods {
    public static JsonPath rawStrToJson(String response) {
        return new JsonPath(response);
    }
}
