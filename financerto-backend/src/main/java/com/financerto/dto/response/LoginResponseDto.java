package com.financerto.dto.response;

public record LoginResponseDto(
		String acessToken,
		String tokenType,
		long expiresInseconds
		) {

}
