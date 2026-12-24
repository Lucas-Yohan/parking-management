package com.lyalencar.parking_management.services;

import com.lyalencar.parking_management.entities.User;
import com.lyalencar.parking_management.exceptions.EntityNotFoundException;
import com.lyalencar.parking_management.exceptions.PasswordInvalidException;
import com.lyalencar.parking_management.exceptions.UsernameUniqueViolationException;
import com.lyalencar.parking_management.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public User save(User user) {
        try {
            return userRepository.save(user);
        }catch (DataIntegrityViolationException ex){
            throw new UsernameUniqueViolationException(String.format("Username %s already registered", user.getUsername()));
        }
    }

    @Transactional(readOnly = true)
    public User searchById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found."));
    }

    @Transactional
    public void updatePassword(Long id, String actualPassword, String newPassword, String passwordConfirm) {
        User user = searchById(id);

        if (!user.getPassword().equals(actualPassword)){
            throw new PasswordInvalidException("Actual password does not match.");
        }

        if (!newPassword.equals(passwordConfirm)){
            throw new PasswordInvalidException("New password does not match with password confirm.");
        }

        if (actualPassword.equals(newPassword)) {
            throw new PasswordInvalidException("New password must be different from actual password.");
        }

        user.setPassword(newPassword);

        userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<User> searchAll() {
        return userRepository.findAll();
    }
}
