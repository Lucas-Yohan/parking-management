package com.lyalencar.parking_management.web.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserResponseDto {
    private Long id;
    private String username;
    private String role;
}
