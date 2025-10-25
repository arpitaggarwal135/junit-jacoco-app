package in.ashokit.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;

import in.ashokit.entity.User;
import in.ashokit.service.UserService;

@WebMvcTest
public class UserRestControllerTest {
	@MockitoBean
	private UserService userService;
	
	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private ObjectMapper mapper;
	
	private static User user;
	
	@BeforeAll
	public static void init() {
		user = new User(1001, "Arpit", 24, "arpit@gmail.com", "pikaa");
	}
	
	@AfterAll
	public static void destroy() {
		user = null;
	}
	
	@Test
	public void addUserTestSuccess() throws Exception {
		when(userService.saveUser(user)).thenReturn("User Saved !!");
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.post("/user")
								.contentType(MediaType.APPLICATION_JSON)
								.content(mapper.writeValueAsString(user));
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(201, actualStatus);
	}
	
	@Test
	public void addUserTestFail() throws Exception {
		when(userService.saveUser(user)).thenThrow(new RuntimeException());
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.post("/user")
								.contentType(MediaType.APPLICATION_JSON)
								.content(mapper.writeValueAsString(user));
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(500, actualStatus);
	}
	
	@Test
	public void getUserTestSuccess() throws Exception {
		when(userService.retrieveUserById(anyInt())).thenReturn(user);
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.get("/user/{uid}", anyInt());
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(200, actualStatus);
	}
	
	@Test
	public void getUserTestFail() throws Exception {
		when(userService.retrieveUserById(anyInt())).thenThrow(new IllegalArgumentException());
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.get("/user/{uid}", anyInt());
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(400, actualStatus);
	}
	
	@Test
	public void getUsersTestSuccess() throws Exception {
		when(userService.retrieveAllUsers()).thenReturn(List.of(user));
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.get("/users");
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(200, actualStatus);
	}
	
	@Test
	public void getUsersTestFail() throws Exception {
		when(userService.retrieveAllUsers()).thenThrow(new RuntimeException());
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.get("/users");
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(500, actualStatus);
	}
	
	@Test
	public void getUserByEmailAndPwdTestSuccess() throws Exception {
		when(userService.retrieveUserByNameAndEmail(anyString(), anyString())).thenReturn(user);
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.get("/user")
									.contentType(MediaType.APPLICATION_JSON)
									.content(mapper.writeValueAsString(user));
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(200, actualStatus);
	}
	
	@Test
	public void getUserByEmailAndPwdTestFail() throws Exception {
		when(userService.retrieveUserByNameAndEmail(anyString(), anyString())).thenThrow(new IllegalArgumentException());
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.get("/user")
									.contentType(MediaType.APPLICATION_JSON)
									.content(mapper.writeValueAsString(user));
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(400, actualStatus);
	}
	
	@Test
	public void updateUserTestSuccess() throws Exception {
		when(userService.modifyUser(user)).thenReturn("User Updated !!");
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.put("/user")
									.contentType(MediaType.APPLICATION_JSON)
									.content(mapper.writeValueAsString(user));
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(200, actualStatus);
	}
	
	@Test
	public void updateUserTestFail() throws Exception {
		when(userService.modifyUser(user)).thenThrow(new RuntimeException());
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.put("/user")
									.contentType(MediaType.APPLICATION_JSON)
									.content(mapper.writeValueAsString(user));
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(500, actualStatus);
	}
	
	@Test
	public void deleteUserTestSuccess() throws Exception {
		when(userService.removeUser(anyInt())).thenReturn("User Deleted !!");
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.delete("/user/{uid}", anyInt());
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(200, actualStatus);
	}
	
	@Test
	public void deleteUserTestFail() throws Exception {
		when(userService.removeUser(anyInt())).thenThrow(new IllegalArgumentException());
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.delete("/user/{uid}", anyInt());
		MvcResult mvcResult = mockMvc.perform(reqBuilder).andReturn();
		MockHttpServletResponse response = mvcResult.getResponse();
		int actualStatus = response.getStatus();
		assertEquals(400, actualStatus);
	}
}
