package commons;

import io.restassured.path.json.JsonPath;

public class utilits {

    // this method take raw json response as string  and convert it into jsonPath object easy for querying
    //Querying
    //دي عشان افصل كل key و value لوحدهم واعرف استخدم كل واحد منهم من ال response لوحده
    public static JsonPath rowToJson(String response)
    {
        JsonPath js = new JsonPath(response);
         return js;

    }
    // jsonpath is tool used to read and extract data easily from json response
}
