package com.example.bootjpaexample;

import com.example.bootjpaexample.Entities.User;
import com.example.bootjpaexample.repository.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class BootjpaexampleApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(BootjpaexampleApplication.class, args);

		UserRepository userRepository=context.getBean(UserRepository.class);

		User user = new User();
		user.setName("Yash Kadam");
		user.setCity("Pune");
		user.setStatus("Placed");

		User user1 = userRepository.save(user);

		System.out.printf(""+user1);

//		List<User> allUser = userRepository.getAllUser();
//		allUser.forEach(e->{
//			System.out.println(e);
//		});


		List<User> userByName = userRepository.getUserByName("Yash Kadam");
		userByName.forEach(e->{
			System.out.println(e);
		});

	}

}
