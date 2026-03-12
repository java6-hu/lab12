package com.fpoly.lab1java6.dao;

import com.fpoly.lab1java6.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleDAO extends JpaRepository<Role, String> {
}
