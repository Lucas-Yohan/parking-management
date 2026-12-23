package com.lyalencar.parking_management.web.controllers;

import com.lyalencar.parking_management.entities.User;
import com.lyalencar.parking_management.services.UserService;
import com.lyalencar.parking_management.web.dto.UserCreateDto;
import com.lyalencar.parking_management.web.dto.UserPasswordDto;
import com.lyalencar.parking_management.web.dto.UserResponseDto;
import com.lyalencar.parking_management.web.dto.mapper.UserMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDto> create(@Valid @RequestBody UserCreateDto createDto){
        User newUser = userService.save(UserMapper.toUsuario(createDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toDto(newUser));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getById(@PathVariable Long id){
        User user = userService.searchById(id);
        return ResponseEntity.status(HttpStatus.OK).body(UserMapper.toDto(user));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody UserPasswordDto dto){
        userService.updatePassword(id, dto.getActualPassword(), dto.getNewPassword(), dto.getPasswordConfirm());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping()
    public ResponseEntity<List<UserResponseDto>> getAll(){
        List<User> users = userService.searchAll();
        return ResponseEntity.status(HttpStatus.OK).body(UserMapper.toListDto(users));
    }
}
