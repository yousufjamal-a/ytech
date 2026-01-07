package com.ytech.backend;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.PostConstruct;

@SpringBootTest
class YtechBackendApplicationTests {

	@Test
	void contextLoads() {
	}

	@PostConstruct
	public void checkPostgresDriver() {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("✅ PostgreSQL Driver FOUND");
		} catch (ClassNotFoundException e) {
			System.out.println("❌ PostgreSQL Driver NOT FOUND");
		}
	}

}
