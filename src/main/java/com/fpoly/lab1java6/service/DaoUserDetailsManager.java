package com.fpoly.lab1java6.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.fpoly.lab1java6.dao.UserDAO;
import com.fpoly.lab1java6.entity.User;

@Service
public class DaoUserDetailsManager implements UserDetailsService {

        @Autowired
        UserDAO userDAO;

        @Override
        public UserDetails loadUserByUsername(String username)
                        throws UsernameNotFoundException {

                User user = userDAO.findById(username)
                                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

                // Lấy role thông qua bảng trung gian UserRole
                String[] roleNames = user.getUserRoles()
                                .stream()
                                .map(ur -> ur.getRole().getId())
                                .toArray(String[]::new);

                return org.springframework.security.core.userdetails.User
                                .withUsername(user.getUsername())
                                .password(user.getPassword())
                                .authorities(roleNames) // ✅ Giữ nguyên ROLE_USER
                                .disabled(!user.isEnabled())
                                .build();
        }
}