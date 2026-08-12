package dev.akash.assignment.Service;

import dev.akash.assignment.Entity.AppUser;
import dev.akash.assignment.Entity.UserRole;
import dev.akash.assignment.Repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerUser(AppUser user) {
        log.info("Attempting to register a new user : {}", user.getUsername());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(UserRole.ROLE_USER);
        userRepository.save(user);
        log.info("User {} registered Successfully with Role User.", user.getUsername());
    }

    public void registerAdmin(AppUser user) {
        log.info("Attempting to register a new admin : {}", user.getUsername());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(UserRole.ROLE_ADMIN);
        userRepository.save(user);
        log.info("User {} registered successfully with Role admin.", user.getUsername());
    }
}
