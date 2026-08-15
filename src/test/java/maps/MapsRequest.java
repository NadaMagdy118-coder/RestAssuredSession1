package maps;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;
import static mapsPayLoad.MapsBeLoad.updatePlaceRequestBody;
import static org.hamcrest.Matchers.equalTo;
import static org.testng.AssertJUnit.assertEquals;

public class MapsRequest {
    @Test
    public void testMapsApi()
    {
        String keyValue = "qaclick123";
        String newAddress = "10 street of bartenderes";  // for update address request
        File jsonFile = new File("src/test/resources/testData/addPlace.json"); // to read body from json file

        RestAssured.baseURI="https://rahulshettyacademy.com/";// عملته global عشان كل مره ي run هيدوس عليه

         String addPlaceResponse= given()
                .queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(jsonFile)
                .when().post("maps/api/place/add/json")
                .then().assertThat().statusCode(200)
                                     .body("scope",equalTo("APP"))  //to assert on key and value in body
                .extract().response().asString(); // يعنى ي return ال response ك string
        System.out.println("Add Place Response"+ addPlaceResponse);

        // to extract id only from response
        JsonPath js = new JsonPath(addPlaceResponse);
        String placeID = js.getString("place_id");  // انا كده هنا مسكت ال place id وهو object هروح استخدمه في ال update request
        System.out.println(" place Id " + placeID);

        //update request
       given().queryParam("key",keyValue)
                .queryParam("place_id",placeID)
                .body(updatePlaceRequestBody(placeID,newAddress))
                .when().put("maps/api/place/update/json")
                .then().assertThat().statusCode(200)
                .body("msg",equalTo("Address successfully updated"))// assert on address that will appear on response body
               .log().body();


       //get place to verify new address
        String getPlaceResponse  = given().queryParam("key",keyValue)
                .queryParam("place_id",placeID)
                .when().get("maps/api/place/get/json")
                .then().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js2 =new JsonPath(getPlaceResponse);
              String actualAddress=  js2.getString("address");
        System.out.println("actual address is "+actualAddress);
        assertEquals(actualAddress,newAddress);

    }
}
