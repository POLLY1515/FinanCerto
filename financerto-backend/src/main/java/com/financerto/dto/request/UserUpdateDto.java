package com.financerto.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserUpdateDto(
		@NotBlank
		String name, 
		
		@NotBlank
		@Email
		String email) {

}
