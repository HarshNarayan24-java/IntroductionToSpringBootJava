package com.example.dto;

import javax.persistence.Column;

import com.example.utils.EmployeeStatus;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeResponseDTO {

	private String name;

	private String username;

	private EmployeeStatus status;
}
