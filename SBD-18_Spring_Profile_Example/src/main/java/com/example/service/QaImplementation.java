package com.example.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("qa")
public class QaImplementation implements PaymentService {

	@Override
	public String paymentGateway() {


		return "This is QA Env";
	}
}
