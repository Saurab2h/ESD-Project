package com.example.SalaryDistribution.security;

import com.example.SalaryDistribution.Entity.Staff;
import com.example.SalaryDistribution.Repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private StaffRepository staffRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        System.out.println("DEBUG: Attempting to load user: " + email);
        Staff staff = staffRepository.findByEmail(email)
                .orElseThrow(() -> {
                    System.out.println("DEBUG: User not found: " + email);
                    return new UsernameNotFoundException("Staff not found with email: " + email);
                });
        System.out.println("DEBUG: User found: " + staff.getEmail() + ", Password: " + staff.getPassword());

        String departmentName = staff.getDepartment() != null ? 
            staff.getDepartment().getName() : "UNKNOWN";
        
        return new User(
                staff.getEmail(),
                staff.getPassword() != null ? staff.getPassword() : "",
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + departmentName.toUpperCase()))
        );
    }
}
