package apitest;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class CreateUserDemo {
	
	static {
		RestAssured.useRelaxedHTTPSValidation();
	}

    @Test
    public void createUser() {

        String requestBody =
        		       "{\n" +
        				" \"name\":\"John\",\n" +
        				" \"job\":\"QA\"\n" +
        				"}";
        //File jsonFile = new File("src/test/resources/users.json");

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
            //.body(jsonFile)

        .when()
            .post("https://reqres.in/api/users")

        .then()
            .statusCode(201)
            .log().body();

        System.out.println("POST Request Successful");
    }
}

//users.json
/*[
 {"name": "John", "job": "QA"},
 {"name": "Tessa", "job": "SDET"}
]*/
		
		