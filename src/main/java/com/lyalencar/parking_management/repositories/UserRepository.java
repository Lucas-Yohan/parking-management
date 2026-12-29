package com.lyalencar.parking_management.repositories;

import com.lyalencar.parking_management.entities.User;
import com.lyalencar.parking_management.entities.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    @Query("select u.role from User u where u.username like :username")
    Optional<Role> findRoleByUsername(@Param("username") String username);
}
