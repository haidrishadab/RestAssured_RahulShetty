package jacksonExample;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonSerialization {

	public static void main(String[] args) throws JsonProcessingException {
		// TODO Auto-generated method stub
		ObjectMapper mapper = new ObjectMapper();
		
		User user = new User("Shadab",25,"shadab@example.com");
		
		String jsonString = mapper.writeValueAsString(user);
		System.out.println(jsonString);

	}

}
