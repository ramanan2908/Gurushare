package APITesting;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.io.File;

public class Tasks {
    public static void postss(){

        File f1 = new File("src/test/resources/JSON/first.json");

        Response res = RestAssured.given().baseUri("https://petstore.swagger.io/v2").contentType("application/json")
                .body(f1)

                .when().post("/pet")

                .then().statusCode(200).extract().response();

        res.prettyPrint();
    }


    public static void post(){
        Pet pt = new Pet();

        pt.setId(1);
        pt.setName("Pommerian");
        pt.setStatus("Available");

        Pet.Category cat = new Pet.Category();
        cat.setId(2);
        cat.setName("Snowy");
        pt.setCategory(cat);

        Pet.Tag tg = new Pet.Tag();
        tg.setId(3);
        tg.setName("Doggie");
        pt.setTags(new Pet.Tag[]{tg});

        pt.setPhotoUrls(new String[]{"Image1"});

        Response res = RestAssured.given().baseUri("https://petstore.swagger.io/v2").contentType("application/json")
                .body(pt)

                .when().post("/pet");

        System.out.println("Response: " + res.asString());


        if (res.getStatusCode() == 200) {
            System.out.println("Pet created successfully!");
        } else {
            System.out.println("Failed to create pet. Status: " + res.getStatusCode());
        }


        res.prettyPrint();
    }



    public static void main(String[] args) {
        post();
    }

}
