package com.example.microservices;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.example.microservices.entity.Movie;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest(webEnvironment=WebEnvironment.MOCK)
@AutoConfigureMockMvc
class MovieApplicationTests {
	
	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
    private ObjectMapper objectMapper;
	
	@Test
	@DisplayName("Create Product")
	public void testCreateMovie() throws Exception {
		
		Movie movie = new Movie();
		movie.setName("Bahubali");
		movie.setDirectors("SS Rajamouli");
		movie.setActors(List.of("Prabhas","Tamanna","Keeravani"));
	
		 var response = mockMvc.perform(post("/movies")
			        .contentType(MediaType.APPLICATION_JSON)
			        .content(objectMapper.writeValueAsString(movie)))
			        .andDo(print())
			        .andExpect(status().isOk())
			        .andExpect(jsonPath("$.id").exists())
			        .andExpect(jsonPath("$.name").value("Bahubali"))
			        .andExpect(jsonPath("$.directors").value("SS Rajamouli"))
			        .andExpect(jsonPath("$.actors").isArray());
	}
	
	@Test
	@DisplayName("GetAllMovies")
	
	public void getAllMovies() throws Exception {
	
	//1)create Request 
    MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/movies/all");
    
    //2)Execute Request and get Result
    
    MvcResult result = mockMvc.perform(request).andReturn();
    
    //3)Read Response From Result 
    
    MockHttpServletResponse response = result.getResponse();
    
    //4)Assert Results using JUnit
    
    assertEquals(HttpStatus.OK.value(),response.getStatus());
    assertNotNull(response.getContentAsString());
    assertEquals(MediaType.APPLICATION_JSON_VALUE,response.getContentAsString());
    
		
		
	}
	
	@Test
	@DisplayName("FetchOneProduct")
	public void fetchOneProduct() throws Exception {
	
	MockHttpServletRequestBuilder request =
			MockMvcRequestBuilders.get("/movies/{id}",1);
	
	MvcResult result = mockMvc.perform(request).andReturn();
	
	MockHttpServletResponse response = result.getResponse();
	
	assertEquals(HttpStatus.OK.value(),response.getStatus());
	assertNotNull(response.getContentAsString());
	assertEquals(MediaType.APPLICATION_JSON_VALUE,response.getContentAsString());
		
	}
	  
	  
	}
	

	


