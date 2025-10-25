package in.ashokit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.User;
import in.ashokit.repo.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepo;
	
	public String saveUser(User user) {
		try {
			userRepo.save(user);
			return "User Saved !!";
		} catch (Exception e) {
			throw new RuntimeException("DB Error !!");
		}
	}
	
	public User retrieveUserById(Integer userId) {
		try {
			Optional<User> optional = userRepo.findById(userId);
			return optional.get();
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid UserId !!");
		}
	}
	
	public List<User> retrieveAllUsers() {
		try {
			return userRepo.findAll();
		} catch (Exception e) {
			throw new RuntimeException("DB Error !!");
		}
	}
	
	public User	retrieveUserByNameAndEmail(String email, String pwd) {
		try {
			return userRepo.findByEmailAndPwd(email, pwd);
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid Credentials !!");
		}
	}
	
	public String modifyUser(User user) {
		try {
			userRepo.save(user);
			return "User Updated !!";
		} catch (Exception e) {
			throw new RuntimeException("DB Error !!");
		}
	}
	
	public String removeUser(Integer userId) {
		try {
			userRepo.deleteById(userId);
			return "User Deleted !!";
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid userId !!");
		}
	}
}
