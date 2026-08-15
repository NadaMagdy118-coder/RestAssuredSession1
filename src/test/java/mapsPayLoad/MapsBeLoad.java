package mapsPayLoad;

public class MapsBeLoad {
    public static String updatePlaceRequestBody(String placeId, String newAddress) {
        return "{\n" +
                "\"place_id\":\"" + placeId + "\",\n" +
                "\"address\":\"" + newAddress + "\",\n" +
                "\"key\":\"qaclick123\"\n" +
                "}\n";
    }
}

