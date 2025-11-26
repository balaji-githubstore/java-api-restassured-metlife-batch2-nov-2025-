package com.metlife.petstore;

import com.fasterxml.jackson.databind.JsonNode;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Demo5ReadJsonFromResponseTest {
    public static String baseUrl = "https://petstore.swagger.io/v2";

    /**
     * Deserialization to JsonPath
     */
    @Test
    public void findValidPetByIdJsonPathTest() {
        String resource = "/pet/{petId}";

        JsonPath response = RestAssured
                .given().pathParams("petId", 10)
                .when().get(baseUrl + resource)
                .then().statusCode(200).extract().jsonPath();

        System.out.println(response.prettify());
        System.out.println(response.getInt("id"));
        System.out.println(response.getString("name"));
        System.out.println(response.getString("category.name"));

        Assert.assertEquals(response.getInt("id"),10);
        Assert.assertEquals(response.getString("name"),"doggie");

    }

    /**
     * Deserialization to JsonNode
     */
    @Test
    public void findValidPetByIdJsonNodeTest() {
        String resource = "/pet/{petId}";

        JsonNode response = RestAssured
                .given().pathParams("petId", 10)
                .when().get(baseUrl + resource)
                .then().statusCode(200).extract().as(JsonNode.class);

        System.out.println(response.get("id"));
        System.out.println(response.get("name"));
        System.out.println(response.get("category").get("id"));
        System.out.println(response.get("tags").get(0).get("id"));
        System.out.println(response.get("tags").get(0).get("name"));
    }
}
