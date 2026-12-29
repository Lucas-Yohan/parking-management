package com.lyalencar.parking_management.jwt;

import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;

public class JwtUserDetails extends User {
    private com.lyalencar.parking_management.entities.User userAuth;

    public JwtUserDetails(com.lyalencar.parking_management.entities.User user) {
        super(user.getUsername(), user.getPassword(), AuthorityUtils.createAuthorityList(user.getRole().name()));
    }

    public Long getId(){
        return this.userAuth.getId();
    }

    public String getRole(){
        return this.userAuth.getRole().name();
    }
}
