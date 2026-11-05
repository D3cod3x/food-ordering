package com.foodorder.auth.config;

import com.foodorder.auth.model.Role;
import com.foodorder.auth.model.User;
import com.foodorder.auth.repository.UserRepository;
import com.foodorder.customer.model.Customer;
import com.foodorder.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Order(2)
@RequiredArgsConstructor
public class AuthDataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUser("admin", "admin@foodorder.local", "admin123", Role.ADMIN, null);
        seedUser("jan", "jan.kowalski@example.com", "password123", Role.USER, "jan.kowalski@example.com");
        seedUser("anna", "anna.nowak@example.com", "password123", Role.USER, "anna.nowak@example.com");
    }

    private void seedUser(String username, String email, String password, Role role, String customerEmail) {
        if (userRepository.existsByUsername(username)) {
            return;
        }

        User user = User.builder()
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(role)
                .build();
        userRepository.save(user);

        if (customerEmail != null) {
            Customer customer = customerRepository.findByEmail(customerEmail).orElse(null);
            if (customer != null) {
                customer.setUser(user);
                customerRepository.save(customer);
            }
        }
    }
}
