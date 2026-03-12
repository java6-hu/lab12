package com.fpoly.lab1java6.dao;

import com.fpoly.lab1java6.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleDAO extends JpaRepository<UserRole, Long> {
}
