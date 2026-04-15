package APITesting;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.io.File;

public class Second_Test {
    public static void post() {
        File f1 = new File("src/test/resources/JSON/first.json");

        Response res = RestAssured.given()
                .baseUri("https://api.restful-api.dev")
                .contentType("application/json")
                .accept("application/json")
                .body(f1)

                .when().patch("/objects/ff8081819c5368bb019c5fd78ebc110e")

                .then().statusCode(200).extract().response();

//        System.out.println(res.jsonPath().getString("year"));
//       id = Integer.parseInt(res.jsonPath().getString("id"));
//        System.out.println();
//        System.out.println(res.asString());
     //       res.then().statusCode(200);
      res.prettyPrint();
    }
    public static void main(String[] args) {
        post();
    }
}
