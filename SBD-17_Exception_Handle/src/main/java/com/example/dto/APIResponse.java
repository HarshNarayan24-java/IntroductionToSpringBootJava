package com.example.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class APIResponse {

	private String errorMessage;

	private int errorCode;

	private LocalDateTime timeStamp;

}
