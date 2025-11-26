package com.metlife.petstore;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Demo4ChainMethodsTest {
    public static String baseUrl = "https://petstore.swagger.io/v2";

    @Test(priority = 1)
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
    @Test(priority = 2)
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

    @Test(priority = 3)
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

    @Test(priority = 4)
    public void deleteInvalidPetByIdTest() {
        String resource = "/pet/{petId}";

        String response = RestAssured
                .given()
                .header("api_key","special-key")
                .pathParams("petId", 700)
                .when().delete(baseUrl + resource)
                .then().statusCode(404).extract().asString();

        System.out.println(response);
    }
}
