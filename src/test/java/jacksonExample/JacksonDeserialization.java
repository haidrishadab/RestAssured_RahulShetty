package jacksonExample;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonDeserialization {

	public static void main(String[] args) throws JsonMappingException, JsonProcessingException {
		// TODO Auto-generated method stub
		ObjectMapper mapper = new ObjectMapper();
		
		String jsonString = "{\"name\":\"Shadab\",\"age\":25,\"email\":\"shadab@example.com\"}";
		
		User userObj = mapper.readValue(jsonString, User.class);
		
		System.out.println(userObj.getName());
		System.out.println(userObj.getAge());
		System.out.println(userObj.getEmail());
		
		
		

	}

}
