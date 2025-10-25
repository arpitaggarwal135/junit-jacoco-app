package in.ashokit.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import in.ashokit.entity.User;
import in.ashokit.repo.UserRepository;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
	@Mock
	private UserRepository userRepo;
	
	@InjectMocks
	private UserService userService;
	
	private static User user;
	
	@BeforeAll
	public static void init() {
		user =  new User(1001, "Arpit", 24, "arpit@gmail.com", "pikaa");
	}
	
	@AfterAll
	public static void destroy() {
		user = null;
	}
	
	@Test
	public void saveUserTestSuccess() {
		when(userRepo.save(user)).thenReturn(user);
		String actual = userService.saveUser(user);
		assertEquals("User Saved !!", actual);
	}
	
	@Test
	public void saveUserTestFail() {
		when(userRepo.save(user)).thenThrow(new RuntimeException("DB Error !!"));
		assertThrows(RuntimeException.class, () -> userService.saveUser(user));
	}
	
	@Test
	public void retrieveUserByIdSuccess() {
		when(userRepo.findById(anyInt())).thenReturn(Optional.of(user));
		User actual = userService.retrieveUserById(1001);
		assertEquals(user, actual);
	}
	
	@Test
	public void retrieveUserByIdFail() {
		when(userRepo.findById(anyInt())).thenThrow(new IllegalArgumentException("Invalid UserId !!"));
		assertThrows(IllegalArgumentException.class, () -> userService.retrieveUserById(1001));
	}
	
	@Test
	public void retriveAllUsersTestSuccess() {
		when(userRepo.findAll()).thenReturn(List.of(user));
		List<User> actual = userService.retrieveAllUsers();
		assertEquals(List.of(user), actual);
	}
	
	@Test
	public void retrieveAllUsersTestFail() {
		when(userRepo.findAll()).thenThrow(new RuntimeException("DB Error !!"));
		assertThrows(RuntimeException.class, () -> userService.retrieveAllUsers());
	}
	
	@Test
	public void retrieveUserByEmailAndPwdTestSuccess() {
		when(userRepo.findByEmailAndPwd(anyString(), anyString())).thenReturn(user);
		User actual = userService.retrieveUserByNameAndEmail(user.getEmail(), user.getPwd());
		assertEquals(user, actual);
	}
	
	@Test
	public void retrieveUserByEmailAndPwdTestFail() {
		when(userRepo.findByEmailAndPwd(anyString(), anyString())).thenThrow(new IllegalArgumentException("Invalid Credentials !!"));
		assertThrows(IllegalArgumentException.class, () -> userService.retrieveUserByNameAndEmail(user.getEmail(), user.getPwd()));
	}
	
	@Test
	public void modifyuserTestSuccess() {
		when(userRepo.save(user)).thenReturn(user);
		String actual = userService.modifyUser(user);
		assertEquals("User Updated !!", actual);
	}
	
	@Test
	public void modifyUserTestFail() {
		when(userRepo.save(user)).thenThrow(new RuntimeException("DB Error !!"));
		assertThrows(RuntimeException.class, () -> userService.modifyUser(user));
	}
	
	@Test
	public void removeUserTestSuccess() {
		doNothing().when(userRepo).deleteById(anyInt());
		String actual = userService.removeUser(1001);
		assertEquals("User Deleted !!", actual);
	}
	
	@Test
	public void removeUserTestFail() {
		doThrow(IllegalArgumentException.class).when(userRepo).deleteById(anyInt());
		assertThrows(IllegalArgumentException.class, () -> userService.removeUser(1001));
	}
}
