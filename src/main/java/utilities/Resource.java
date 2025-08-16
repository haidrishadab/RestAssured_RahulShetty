package utilities;
import java.util.*;

public enum Resource {
	
	postResource("/maps/api/place/add/json"),
	getResource("/maps/api/place/get/json"),
	putResource("/maps/api/place/update/json"),
	deleteResource("/maps/api/place/delete/json");
	
	
	private String  resource;
	
	Resource(String resource){
		this.resource = resource;
	}
	
	public String getResource() {
		return resource;
	}
	

}
