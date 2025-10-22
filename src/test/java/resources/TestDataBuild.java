package resources;

import pojo.AddPlacePojo;
import pojo.Location;

import java.util.ArrayList;
import java.util.List;

public class TestDataBuild {

    public AddPlacePojo addPlacePayload(String name, String language, String address){
        AddPlacePojo addPlacePojo = new AddPlacePojo();
        addPlacePojo.setAccuracy(25);
        addPlacePojo.setAddress(address);
        addPlacePojo.setName(name);
        addPlacePojo.setLanguage(language);
        addPlacePojo.setWebsite("https://www.google.com");
        addPlacePojo.setPhone_number("8879113677");

        Location location = new Location();
        location.setLat(-78.789654);
        location.setLng(90.21546);
        addPlacePojo.setLocation(location);

        List<String> typeList = new ArrayList<>();
        typeList.add("shoes");
        typeList.add("keys");
        addPlacePojo.setTypes(typeList);

        return addPlacePojo;
    }
}
