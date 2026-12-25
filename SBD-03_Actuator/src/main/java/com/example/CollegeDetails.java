package com.example;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Endpoint(id = "college")
public class CollegeDetails {

	public Map<String, Object> collegeDetails() {
		Map<String, Object> details = new HashMap<>();
		details.put("name", "DY Patil");
		details.put("course", "	CS");
		details.put("year", "4 years");
		return details;
	}
}