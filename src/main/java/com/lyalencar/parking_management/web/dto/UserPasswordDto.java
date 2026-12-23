package com.lyalencar.parking_management.web.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserPasswordDto {
    private String actualPassword;
    private String newPassword;
    private String passwordConfirm;
}
