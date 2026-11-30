
package com.financerto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.financerto.dto.request.UserRequestDto;
import com.financerto.dto.request.UserUpdateDto;
import com.financerto.dto.response.UserResponseDto;
import com.financerto.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> register(
            @Valid @RequestBody UserRequestDto request) {

        UserResponseDto response = userService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> findMe(
            Authentication authentication) {

        return ResponseEntity.ok(
                userService.findMe(authentication));
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponseDto> updateMe(
            Authentication authentication,
            @Valid @RequestBody UserUpdateDto dto) {

        return ResponseEntity.ok(
                userService.updateMe(authentication, dto));
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteMe(
            Authentication authentication) {

        userService.deleteMe(authentication);

        return ResponseEntity.noContent().build();
    }
}
