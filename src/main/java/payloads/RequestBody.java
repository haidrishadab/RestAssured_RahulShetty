package payloads;
import java.io.IOException;
import java.util.Arrays;
import java.util.Properties;
//import static payloads.RequestBody;

import pojoclasses.*;
import utilities.LoadConfig;





public class RequestBody {
	
	public AddPlace postBody() {
		Location location = new Location();
        location.setLat(-38.383494);
        location.setLng(33.427362);

        // Create place
        AddPlace place = new AddPlace();
        place.setLocation(location);
        place.setAccuracy(50);
        place.setName("Frontline house");
        place.setPhone_number("(+91) 983 893 3937");
        place.setAddress("29, side layout, cohen 09");
        place.setTypes(Arrays.asList("shoe park", "shop"));
        place.setWebsite("http://google.com");
        place.setLanguage("French-IN");

        return place;
	}
	
	public String updateBody(String address) throws IOException {
		return "{\n" +
			    "\"place_id\":\"" + LoadConfig.loadConfig().getProperty("place_id") + "\",\n" +
			    "\"address\":\"" + address + "\",\n" +
			    "\"key\":\"qaclick123\"\n" +
			    "}";
	}
	
	public String deleteBody() throws IOException {
		

		return "{\r\n"
			    + "\"place_id\":\"" + LoadConfig.loadConfig().getProperty("place_id") + "\"\r\n"
			    + "}";
		
	}

}
