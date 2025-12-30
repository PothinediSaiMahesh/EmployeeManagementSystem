package com.example.microservices;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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
		
		//1)Create Request By Using Mocking
		
	  Movie movie = new Movie();
	  movie.setName("MaheshSaiNaidu");
	  movie.setDirectors("RajaMouli");
	  movie.setActors(List.of("manoj", "mani", "manisharma"));
	  MockHttpServletRequestBuilder  request =
			MockMvcRequestBuilders.post("/movies/save")
			.contentType(MediaType.APPLICATION_JSON)
			.content(objectMapper.writeValueAsString(movie));
		 
	    //2)Execute Request and get Result
	
	  MvcResult result = mockMvc.perform(request).andReturn();
		
		//3)Read Response From Result 
	  MockHttpServletResponse response = result.getResponse();
	  
	    //4)Assert Results using JUnit
	  System.out.println("STATUS  : " + response.getStatus());
	  System.out.println("BODY    : " + response.getContentAsString());
	  assertEquals(HttpStatus.CREATED.value(), response.getStatus());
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
		
	}
	  
	  
	}
	

	


