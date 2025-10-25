package in.ashokit.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.entity.User;
import in.ashokit.service.UserService;

@RestController
public class UserRestController {
	@Autowired
	private UserService userService;
	
	@PostMapping("/user")
	public ResponseEntity<String> addUser(@RequestBody User user) {
		String msg = null;
		try {
			msg = userService.saveUser(user);
			return new ResponseEntity<>(msg, HttpStatus.CREATED);
		} catch (Exception e) {
			msg = "DB Error !!";
			return new ResponseEntity<>(msg, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/user/{uid}")
	public ResponseEntity<User> getUser(@PathVariable("uid") Integer userId) {
		User user = null;
		try {
			user = userService.retrieveUserById(userId);
			return new ResponseEntity<>(user, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(user, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/users")
	public ResponseEntity<List<User>> getAllUsers() {
		List<User> list = null;
		try {
			list = userService.retrieveAllUsers();
			return new ResponseEntity<>(list, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(list, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/user")
	public ResponseEntity<User> getUserByEmailAndPwd(@RequestBody User reqData) {
		User user = null;
		try {
			user = userService.retrieveUserByNameAndEmail(reqData.getEmail(), reqData.getPwd());
			return new ResponseEntity<>(user, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(user, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PutMapping("/user")
	public ResponseEntity<String> updateUser(@RequestBody User user) {
		String msg = null;
		try {
			msg = userService.modifyUser(user);
			return new ResponseEntity<>(msg, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(msg, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@DeleteMapping("/user/{uid}")
	public ResponseEntity<String> deleteUser(@PathVariable("uid") Integer userId) {
		String msg = null;
		try {
			msg = userService.removeUser(userId);
			return new ResponseEntity<>(msg, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(msg, HttpStatus.BAD_REQUEST);
		}
	}
}
			