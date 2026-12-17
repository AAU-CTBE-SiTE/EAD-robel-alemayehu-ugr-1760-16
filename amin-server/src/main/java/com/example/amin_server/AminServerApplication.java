package com.example.amin_server;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableAdminServer
@SpringBootApplication
public class AminServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(AminServerApplication.class, args);
	}

}
