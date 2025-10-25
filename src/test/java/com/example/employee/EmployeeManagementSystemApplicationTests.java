package com.example.employee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest(webEnvironment=WebEnvironment.MOCK)
@AutoConfigureMockMvc
class EmployeeManagementSystemApplicationTests {
	
	@Autowired
	private MockMvc mockMvc;
	
	@Test
	@Order(1)
	@DisplayName("PostMethod")
	public void createMethod() throws Exception {
		
	//1)create Request By Using mocking
	
	MockHttpServletRequestBuilder request  = 	
			MockMvcRequestBuilders.post("/api/employees")
			.contentType(MediaType.APPLICATION_JSON)
			.content("{ \"firstName\": \"raj\", \"lastName\": \"kumar\", \"email\": \"kumm@example.com\",\"department\": \"IT\", \"dateOfJoining\": \"2025-10-11\"}");
	//2)execute request and get Result
	
	MvcResult result = mockMvc.perform(request).andReturn();
	
	//3)Read Response from result

	MockHttpServletResponse response = result.getResponse();
	
	//4)Asset Results using junit
	
	assertEquals(HttpStatus.OK.value(),response.getStatus());
//	assertNotNull(response.getContentAsString());
//	assertEquals(MediaType.APPLICATION_JSON,response.getContentType());
//	
			
		
	}
	@Test
	@Order(2)
	@DisplayName("getMethod")
	public void getMethod() throws Exception {
		
	MockHttpServletRequestBuilder request = 
			MockMvcRequestBuilders.get("/api/employees/{id}",9);
	MvcResult result = mockMvc.perform(request).andReturn();
	MockHttpServletResponse response = result.getResponse();
	assertEquals(HttpStatus.OK.value(),response.getStatus());
//	assertNotNull(response.getContentAsString());
//	assertEquals(MediaType.APPLICATION_JSON,response.getContentType());
		
	}
	@Test
	@Order(3)
	@DisplayName("deleteMethod")
	public void deleteMethod() throws Exception {
		
	MockHttpServletRequestBuilder request = 
			MockMvcRequestBuilders.delete("/api/employees/{id}",19);
	MvcResult result = mockMvc.perform(request).andReturn();
	MockHttpServletResponse response = result.getResponse();
	System.out.println("Actual HTTP Status: " + response.getStatus());
	assertEquals(HttpStatus.NO_CONTENT.value(),response.getStatus());
//	assertNotNull(response.getContentAsString());
//	assertEquals(MediaType.APPLICATION_JSON,response.getContentType());
		
	}
	@Test
	@Order(4)
	@DisplayName("PutMethod")
	public void putMethod() throws Exception {
		
	//1)create Request By Using mocking
	
	MockHttpServletRequestBuilder request  = 	
			MockMvcRequestBuilders.put("/api/employees/{id}",20)
			.contentType(MediaType.APPLICATION_JSON)
			.content("{ \"firstName\": \"potnuri\", \"lastName\": \"lahari priya\", \"email\": \"lahari@example.com\",\"department\": \"Networking\", \"dateOfJoining\": \"2024-03-19\"}");
	//2)execute request and get Result
	
	MvcResult result = mockMvc.perform(request).andReturn();
	
	//3)Read Response from result

	MockHttpServletResponse response = result.getResponse();
	
	//4)Asset Results using junit
	
	assertEquals(HttpStatus.OK.value(),response.getStatus());
//	assertNotNull(response.getContentAsString());
//	assertEquals(MediaType.APPLICATION_JSON,response.getContentType());
//	
			
		
	}
	

	
	
}
