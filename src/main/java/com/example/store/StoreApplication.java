package com.example.store;

import com.example.store.entites.Address;
import com.example.store.entites.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
//		ApplicationContext context = SpringApplication.run(StoreApplication.class, args);

		// builder design pattern
		var user = User.builder()
				.name("John")
				.password("password")
				.email("john@email.com")
				.build();

		var address = Address.builder()
				.street("street")
				.city("city")
				.state("state")
				.zip("zip")
				.build();

		user.addAddress(address);
		System.out.println(user);
	}

}
