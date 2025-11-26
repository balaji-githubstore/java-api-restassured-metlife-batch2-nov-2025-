package com.metlife.petstore;

import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo1GetMethodsTest {
    public static String baseUrl = "https://petstore.swagger.io/v2";

    /**
     * path parameter - valid
     */
    @Test
    public void findValidPetByIdTest() {
        String resource = "/pet/{petId}";

        String response = RestAssured
                .given().pathParams("petId", 10)
                .when().get(baseUrl + resource)
                .then().statusCode(200).extract().asString();

        System.out.println(response);
        Assert.assertTrue(response.contains("10"));
        Assert.assertTrue(response.contains("Ola"));
    }

    /**
     * path parameter - invalid
     */
    @Test
    public void findInvalidPetByIdTest() {
        String resource = "/pet/{petId}";

        String response = RestAssured
                .given().pathParams("petId", 8888)
                .when().get(baseUrl + resource)
                .then().statusCode(404).extract().asString();

        System.out.println(response);
    }

    /**
     * query parameter - valid
     */
    @Test
    public void findPetByValidStatus()
    {
        String resource = "/pet/findByStatus";

        String response = RestAssured
                .given().queryParam("status","sold")
                .when().get(baseUrl + resource)
                .then().statusCode(200).log().all().extract().asString();

        System.out.println(response);
    }

}
