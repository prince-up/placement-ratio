package com.placementportal.service;

import com.placementportal.dto.auth.AuthResponse;
import com.placementportal.dto.auth.LoginRequest;
import com.placementportal.dto.auth.RegisterRequest;
import com.placementportal.entity.Admin;
import com.placementportal.entity.Company;
import com.placementportal.entity.Role;
import com.placementportal.entity.Student;
import com.placementportal.entity.User;
import com.placementportal.exception.BadRequestException;
import com.placementportal.repository.AdminRepository;
import com.placementportal.repository.CompanyRepository;
import com.placementportal.repository.StudentRepository;
import com.placementportal.repository.UserRepository;
import com.placementportal.security.JwtService;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final CompanyRepository companyRepository;
    private final AdminRepository adminRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final ActivityLogService activityLogService;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }

        User savedUser;
        if (request.role() == Role.ROLE_STUDENT) {
            Student student = Student.builder()
                    .fullName(request.fullName())
                    .email(request.email())
                    .password(passwordEncoder.encode(request.password()))
                    .role(Role.ROLE_STUDENT)
                    .enabled(true)
                    .enrollmentNo(request.enrollmentNo())
                    .branch(request.branch())
                    .cgpa(request.cgpa() == null ? BigDecimal.ZERO : BigDecimal.valueOf(request.cgpa()))
                    .backlogs(request.backlogs() == null ? 0 : request.backlogs())
                    .build();
            savedUser = studentRepository.save(student);
        } else if (request.role() == Role.ROLE_COMPANY) {
            Company company = Company.builder()
                    .fullName(request.fullName())
                    .email(request.email())
                    .password(passwordEncoder.encode(request.password()))
                    .role(Role.ROLE_COMPANY)
                    .enabled(true)
                    .companyName(request.companyName())
                    .website(request.website())
                    .build();
            savedUser = companyRepository.save(company);
        } else {
            Admin admin = Admin.builder()
                    .fullName(request.fullName())
                    .email(request.email())
                    .password(passwordEncoder.encode(request.password()))
                    .role(Role.ROLE_ADMIN)
                    .enabled(true)
                    .department("Placement Cell")
                    .employeeCode("ADM-001")
                    .build();
            savedUser = adminRepository.save(admin);
        }
        activityLogService.record(savedUser.getEmail(), "REGISTER", "Created new account with role " + savedUser.getRole());
        return new AuthResponse(jwtService.generateToken(savedUser), "Bearer", savedUser.getId(), savedUser.getFullName(), savedUser.getEmail(), savedUser.getRole());
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new BadRequestException("Invalid credentials"));
        activityLogService.record(user.getEmail(), "LOGIN", "User logged in successfully");
        return new AuthResponse(jwtService.generateToken(user), "Bearer", user.getId(), user.getFullName(), user.getEmail(), user.getRole());
    }
}
