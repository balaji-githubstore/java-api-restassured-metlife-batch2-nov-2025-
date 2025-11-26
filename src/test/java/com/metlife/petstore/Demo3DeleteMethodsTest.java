package com.metlife.petstore;

import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo3DeleteMethodsTest {
    public static String baseUrl = "https://petstore.swagger.io/v2";

    /**
     * path parameter - valid
     */
    @Test
    public void deleteValidPetByIdTest() {
        String resource = "/pet/{petId}";

        String response = RestAssured
                .given()
                .header("api_key","special-key")
                .pathParams("petId", 700)
                .when().delete(baseUrl + resource)
                .then().statusCode(200).extract().asString();

        System.out.println(response);
    }
}
