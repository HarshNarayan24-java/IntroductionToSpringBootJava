package com.example.service;

import org.springframework.context.PayloadApplicationEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevImplementation implements PaymentService {
	
	
	@Override
	public String paymentGateway() {
 
		return "This is Dev Env";
	}

}
