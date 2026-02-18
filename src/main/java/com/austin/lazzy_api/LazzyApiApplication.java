package com.austin.lazzy_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class LazzyApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(LazzyApiApplication.class, args);
	}

}
