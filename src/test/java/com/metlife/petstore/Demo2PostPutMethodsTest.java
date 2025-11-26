package com.metlife.petstore;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Demo2PostPutMethodsTest {
    public static String baseUrl = "https://petstore.swagger.io/v2";

    /**
     * Add Pet - Post
     * Json as Hardcoded string
     *
     */
    @Test
    public void addValidPetTest() {
        String resource = "/pet";

        String jsonStr="{\n" +
                "  \"id\": 601,\n" +
                "  \"category\": {\n" +
                "    \"id\": 0,\n" +
                "    \"name\": \"string\"\n" +
                "  },\n" +
                "  \"name\": \"doggie-600\",\n" +
                "  \"photoUrls\": [\n" +
                "    \"string\"\n" +
                "  ],\n" +
                "  \"tags\": [\n" +
                "    {\n" +
                "      \"id\": 0,\n" +
                "      \"name\": \"string-tag600\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        String response = RestAssured
                .given()
                .header("Content-Type","application/json")
                .body(jsonStr)
                .when().post(baseUrl + resource)
                .then().statusCode(200).extract().asString();

        System.out.println(response);
    }

    @Test
    public void addValidPetUsingJsonFileTest() throws FileNotFoundException {
        String resource = "/pet";

        //read json file and convert to string
        FileInputStream file=new FileInputStream("src/test/resources/test-data/add_new_pet.json");
        JsonPath jsonPath=new JsonPath(file);
        String jsonStr=jsonPath.prettify();

        String response = RestAssured
                .given()
                .header("Content-Type","application/json")
                .body(jsonStr)
                .when().post(baseUrl + resource)
                .then().statusCode(200).extract().asString();

        System.out.println(response);
    }

    /**
     * Update pet using json file
     * @throws FileNotFoundException
     */
    @Test
    public void updateValidPetUsingJsonFileTest() throws FileNotFoundException {
        String resource = "/pet";

        //read json file and convert to string
        FileInputStream file=new FileInputStream("src/test/resources/test-data/update_pet.json");
        JsonPath jsonPath=new JsonPath(file);
        String jsonStr=jsonPath.prettify();

        String response = RestAssured
                .given()
                .header("Content-Type","application/json")
                .body(jsonStr)
                .when().put(baseUrl + resource)
                .then().statusCode(200).extract().asString();

        System.out.println(response);
    }
}
