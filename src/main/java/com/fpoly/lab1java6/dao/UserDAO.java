package com.fpoly.lab1java6.dao;

import com.fpoly.lab1java6.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDAO extends JpaRepository<User, String> {
}
