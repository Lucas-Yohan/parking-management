package com.lyalencar.parking_management.jwt;

import com.lyalencar.parking_management.entities.User;
import com.lyalencar.parking_management.entities.enums.Role;
import com.lyalencar.parking_management.services.UserService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JwtUserDetailsService implements UserDetailsService {

    private final UserService userService;

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        User user = userService.findByUsername(username);
        return new JwtUserDetails(user);
    }

    public JwtToken getTokenAuthenticated(String username){
        Optional<Role> role = userService.findRoleByUsername(username);
        return JwtUtils.createToken(username, role.toString().substring("ROLE_".length()));
    }


}
