package com.Attendance.BackEnd_Attendance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackEndAttendanceApplication {

	public static void main(String[] args) {

		System.out.println("⚙️ App starting on port: " + System.getenv("PORT"));
		SpringApplication.run(BackEndAttendanceApplication.class, args);
	}

}