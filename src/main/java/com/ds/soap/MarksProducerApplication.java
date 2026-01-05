package com.ds.soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.ds.soap")
public class MarksProducerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MarksProducerApplication.class, args);
	}

}
