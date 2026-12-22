package com.lyalencar.parking_management.repositories;

import com.lyalencar.parking_management.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
