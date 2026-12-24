package com.lyalencar.parking_management.web.controllers;

import com.lyalencar.parking_management.entities.User;
import com.lyalencar.parking_management.services.UserService;
import com.lyalencar.parking_management.web.dto.UserCreateDto;
import com.lyalencar.parking_management.web.dto.UserPasswordDto;
import com.lyalencar.parking_management.web.dto.UserResponseDto;
import com.lyalencar.parking_management.web.dto.mapper.UserMapper;
import com.lyalencar.parking_management.web.exception.ErrorMessage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Users", description = "Provides all operations for managing user records.")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "Create a new user", description = "Resource to create a new user",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Resource created successful",
                    content = @Content(mediaType = "Application/Json", schema = @Schema(implementation = UserResponseDto.class))),
                    @ApiResponse(responseCode = "409", description = "User e-mail already registered",
                            content = @Content(mediaType = "Application/Json", schema = @Schema(implementation = ErrorMessage.class))),
                    @ApiResponse(responseCode = "422", description = "Some fields contain invalid data",
                            content = @Content(mediaType = "Application/Json", schema = @Schema(implementation = ErrorMessage.class))),
            }
    )
    @PostMapping
    public ResponseEntity<UserResponseDto> create(@Valid @RequestBody UserCreateDto createDto){
        User newUser = userService.save(UserMapper.toUsuario(createDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toDto(newUser));
    }

    @Operation(summary = "Fetch user by id", description = "Resource to find a user by id",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Resource retrieved successful",
                            content = @Content(mediaType = "Application/Json", schema = @Schema(implementation = UserResponseDto.class))),
                    @ApiResponse(responseCode = "404", description = "User not found",
                            content = @Content(mediaType = "Application/Json", schema = @Schema(implementation = ErrorMessage.class)))
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getById(@PathVariable Long id){
        User user = userService.searchById(id);
        return ResponseEntity.status(HttpStatus.OK).body(UserMapper.toDto(user));
    }

    @Operation(summary = "Update password", description = "Resource to update user password",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Resource updated",
                            content = @Content(mediaType = "Application/Json")),
                    @ApiResponse(responseCode = "400", description = "Password does not match",
                            content = @Content(mediaType = "Application/Json", schema = @Schema(implementation = ErrorMessage.class))),
                    @ApiResponse(responseCode = "404", description = "User not found",
                            content = @Content(mediaType = "Application/Json", schema = @Schema(implementation = ErrorMessage.class))),
                    @ApiResponse(responseCode = "422", description = "Some fields contain invalid inputs",
                            content = @Content(mediaType = "Application/Json", schema = @Schema(implementation = ErrorMessage.class)))
            }
    )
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
