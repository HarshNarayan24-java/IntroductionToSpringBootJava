package com.example;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Endpoint(id = "student")
public class StudentDetails {

	@ReadOperation
	public Map<String, Object> studentDetails() {
		Map<String, Object> details = new HashMap<>();
		details.put("id", 1);
		details.put("course", "Full Stack Java");
		details.put("year", "6 months");
		return details;
	}
}