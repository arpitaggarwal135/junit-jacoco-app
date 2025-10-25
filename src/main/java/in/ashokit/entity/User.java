package in.ashokit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "USER_TBL")
public class User {
	@Id
	@Column(name = "USER_ID")
	private Integer userId;
	
	@Column(name = "USER_NAME")
	private String name;
	
	@Column(name = "USER_AGE")
	private Integer age;
	
	@Column(name = "USER_EMAIL")
	private String email;
	
	@Column(name = "USER_PWD")
	private String pwd;
}
