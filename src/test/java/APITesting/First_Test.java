package APITesting;

import com.google.gson.JsonObject;
import io.restassured.RestAssured;
import io.restassured.response.Response;
//import org.json.JSONObject;

import java.io.File;

public class First_Test {

    public static void get() {
//        RestAssured.baseURI = "https://petstore.swagger.io";
//        Response res = RestAssured.get("/v2/store/inventory");
//        //System.out.println(res);
//        System.out.println(res.statusCode());
//        res.then().assertThat().statusCode(200);

        System.out.println("Started");

        RestAssured.given().baseUri("https://dotesthere.com").contentType("application/json").accept("application/json")
                .when().get("/api/users").then().assertThat().statusCode(200);

        System.out.println("Ended");
    }

    public static void post(){

        System.out.println("Started");
        File jsonFile = new File("src/test/resources/JSON/electronic.json");

        Response res = RestAssured.given().baseUri("https://api.restful-api.dev").contentType("application/json").accept("application/json")
                .body(jsonFile).when().post("/objects");

        res.then().assertThat().statusCode(200);
        res.prettyPrint();

        System.out.println("Ended");
    }

    public static void main(String[] args) {
        post();
    }
}
