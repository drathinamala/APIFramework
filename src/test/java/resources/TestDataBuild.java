package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.Location;
import pojo.PlaceID;
import pojo.Serialize;

public class TestDataBuild {

	public Serialize addPlacePayload(String name, String language, String address) {
		Serialize serialize = new Serialize();
	serialize.setAccuracy(50);
	serialize.setAddress(address);
	serialize.setLanguage(language);
		
		serialize.setName(name);
		serialize.setPhone_number("(+91) 123 469 8999");
		serialize.setWebsite("http://cvs.com");
		
		Location location = new Location();
		location.setLat(-38.383494);
		location.setLng(33.427362);
		
		serialize.setLocation(location);
		
		List<String> types = new ArrayList<String>();
		types.add("shoe park");
		types.add("shop");
		serialize.setTypes(types);
		return serialize;
}
	
	public PlaceID deletePlacePayload(String place_id) {
		 PlaceID placeID = new PlaceID();
		 placeID.setPlace_id(place_id);
		 return placeID;
		
	}
}
