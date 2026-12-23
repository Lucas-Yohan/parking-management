package com.lyalencar.parking_management.web.dto.mapper;

import com.lyalencar.parking_management.entities.User;
import com.lyalencar.parking_management.web.dto.UserCreateDto;
import com.lyalencar.parking_management.web.dto.UserResponseDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;

import java.util.List;
import java.util.stream.Collectors;

public class UserMapper {

    public static User toUsuario(UserCreateDto dto){
        return new ModelMapper().map(dto, User.class);
    }

    public static UserResponseDto toDto(User user){
        String role =   user.getRole().name().substring("ROLE_".length());
        PropertyMap<User, UserResponseDto> props = new PropertyMap<User, UserResponseDto>() {
            @Override
            protected void configure() {
                map().setRole(role);
            }
        };

        ModelMapper mapper = new ModelMapper();
        mapper.addMappings(props);

        return mapper.map(user, UserResponseDto.class);
    }

    public static List<UserResponseDto> toListDto(List<User> users){
        return users.stream().map(UserMapper::toDto).collect(Collectors.toList());
    }

}
