
package com.financerto.services;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.financerto.dto.request.UserRequestDto;
import com.financerto.dto.request.UserUpdateDto;
import com.financerto.dto.response.UserResponseDto;
import com.financerto.entities.User;
import com.financerto.exceptions.EmailAlreadyExistsException;
import com.financerto.exceptions.ResourceNotFoundException;
import com.financerto.mapper.UserMapper;
import com.financerto.repositories.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            UserMapper userMapper,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto register(UserRequestDto dto) {

        if (userRepository.existsByEmail(dto.email())) {
            throw new EmailAlreadyExistsException(
                    "Este e-mail já está cadastrado!");
        }

        User user = userMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.password()));

        User userSalvo = userRepository.save(user);

        return userMapper.toResponseDto(userSalvo);
    }

    public UserResponseDto findMe(Authentication authentication) {

        User user = findAuthenticatedUser(authentication);

        return userMapper.toResponseDto(user);
    }

    public UserResponseDto updateMe(
            Authentication authentication,
            UserUpdateDto request) {

        User user = findAuthenticatedUser(authentication);

        if (!user.getEmail().equals(request.email())
                && userRepository.existsByEmail(request.email())) {

            throw new EmailAlreadyExistsException(
                    "Este e-mail já está cadastrado!");
        }

        userMapper.updateEntity(request, user);

        User updatedUser = userRepository.save(user);

        return userMapper.toResponseDto(updatedUser);
    }

    public void deleteMe(Authentication authentication) {

        User user = findAuthenticatedUser(authentication);

        userRepository.delete(user);
    }

    private User findAuthenticatedUser(Authentication authentication) {

        if (authentication == null
                || !authentication.isAuthenticated()) {
            throw new ResourceNotFoundException(
                    "Usuário autenticado não encontrado.");
        }

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuário autenticado não encontrado."));
    }
}
