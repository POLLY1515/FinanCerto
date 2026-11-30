package com.financerto.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequestDto(
		@NotBlank(message = "O e-mail é obrigatório.")
		@Email(message = "Informe um em-mail válido.")
		@Size(max = 160)
		String email,
		
		@NotBlank(message = " A senha é obrigatória.")
		String password
		) {

}
