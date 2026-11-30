package com.financerto.mapper;


import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.financerto.dto.request.UserRequestDto;
import com.financerto.dto.request.UserUpdateDto;
import com.financerto.dto.response.UserResponseDto;
import com.financerto.entities.User;


@Mapper(componentModel = "spring")
public interface UserMapper {
	
	
	 // Converte UserRequestDto em User
	@Mapping(target = "id", ignore = true)
    User toEntity(UserRequestDto dto);

    // Converte User em UserResponseDto
    UserResponseDto toResponseDto(User user);

	List<UserResponseDto> toResponseDtoList(List<User> user);
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "password", ignore = true)
	void updateEntity(
		    UserUpdateDto dto,
		    @MappingTarget User user
		);

}
