package com.example.epic.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Properties;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(DemoApplication.class);

		// We are force-injecting the database settings straight into the runtime engine!
		Properties properties = new Properties();
		properties.setProperty("spring.h2.console.enabled", "true");
		properties.setProperty("spring.h2.console.path", "/h2-console");
		properties.setProperty("spring.datasource.url", "jdbc:h2:mem:testdb");
		properties.setProperty("spring.datasource.driver-class-name", "org.h2.Driver");
		properties.setProperty("spring.jpa.defer-datasource-initialization", "true");

		app.setDefaultProperties(properties);
		app.run(args);
	}
}